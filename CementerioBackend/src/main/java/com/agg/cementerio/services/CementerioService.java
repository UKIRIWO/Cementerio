package com.agg.cementerio.services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.agg.cementerio.dto.CementerioDTO;
import com.agg.cementerio.entities.Cementerio;
import com.agg.cementerio.entities.Gestor;
import com.agg.cementerio.entities.Localidad;
import com.agg.cementerio.mapper.CementerioMapper;
import com.agg.cementerio.repositories.CementerioRepository;
import com.agg.cementerio.repositories.GestorRepository;
import com.agg.cementerio.repositories.LocalidadRepository;
import com.agg.cementerio.security.AuthenticationFacade;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CementerioService {

    private final CementerioRepository cementerioRepository;
    private final GestorRepository gestorRepository;
    private final LocalidadRepository localidadRepository;
    private final CementerioMapper cementerioMapper;
    private final AuthenticationFacade authenticationFacade;

    public List<CementerioDTO> listarPorGestor(String username) {
        return cementerioRepository.findGestorByNombreUsuario(username)
                .stream()
                .map(cementerioMapper::toDTO)
                .toList();
    }

    public List<CementerioDTO> listarTodos() {
        return cementerioRepository.findAll()
                .stream()
                .map(cementerioMapper::toDTO)
                .toList();
    }

    public CementerioDTO guardar(CementerioDTO dto) {

        Gestor gestor = gestorRepository.findById(dto.getIdGestor())
                .orElseThrow(() -> new RuntimeException("Gestor no encontrado"));

        Localidad localidad = localidadRepository.findById(dto.getIdLocalidad())
                .orElseThrow(() -> new RuntimeException("Localidad no encontrada"));

        Cementerio entidad = cementerioMapper.toEntity(dto, gestor, localidad);
        Cementerio guardado = cementerioRepository.save(entidad);

        return cementerioMapper.toDTO(guardado);
    }

    public CementerioDTO obtenerParaGestion(Integer id, String username) {
        Cementerio cem = cementerioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cementerio no encontrado"));

        boolean esDueno = username != null
                && !"anonymousUser".equals(username)
                && cem.getGestor().getUser().getUsername().equals(username);

        CementerioDTO dto = cementerioMapper.toDTO(cem);
        dto.setEsDueno(esDueno);
        return dto;
    }

    @Transactional
    public CementerioDTO actualizar(Integer id, CementerioDTO dto, MultipartFile archivo) throws IOException {
        Cementerio entity = cementerioRepository.findById(id).orElseThrow();
        entity.setNombre(dto.getNombre());
        entity.setDireccion(dto.getDireccion());
        entity.setMaxNichos(dto.getMaxNichos());
        entity.setAnosMaxConcesion(dto.getAnosMaxConcesion());
        entity.setMinAnosExhumar(dto.getMinAnosExhumar());
        entity.setPosibilidadRenovacion(dto.getPosibilidadRenovacion());

        if (dto.getIdLocalidad() != null && dto.getIdLocalidad() > 0) {
            Localidad localidad = localidadRepository.findById(dto.getIdLocalidad())
                    .orElseThrow(() -> new RuntimeException("Localidad no encontrada"));
            entity.setLocalidad(localidad);
        }
        cementerioRepository.save(entity);

        // 2. Si viene archivo, sobrescribir
        if (archivo != null && !archivo.isEmpty()) {
            String nombreArchivo = id + ".png";
            Path ruta = Paths.get("CementerioBackend", "src", "main", "resources", "static", "mapas")
                    .resolve(nombreArchivo);
            Files.copy(archivo.getInputStream(), ruta, StandardCopyOption.REPLACE_EXISTING);
        }

        return cementerioMapper.toDTO(entity);
    }

    @Transactional
    public CementerioDTO crear(CementerioDTO dto, String username) {
        Gestor gestor = gestorRepository.findByUser_Username(username)
                .orElseThrow(() -> new RuntimeException("Gestor no encontrado"));

        Localidad localidad = localidadRepository.findById(dto.getIdLocalidad())
                .orElseThrow(() -> new RuntimeException("Localidad no encontrada"));

        Cementerio entity = cementerioMapper.toEntity(dto, gestor, localidad);

        return cementerioMapper.toDTO(cementerioRepository.save(entity));
    }

    public CementerioDTO crearConMapa(CementerioDTO dto, String username, MultipartFile archivo) throws IOException {
        CementerioDTO creado = this.crear(dto, username);

        String nombreArchivo = creado.getId() + ".png";
        Path rutaDestino = Paths.get("CementerioBackend", "src", "main", "resources", "static", "mapas")
                .resolve(nombreArchivo);

        Files.copy(archivo.getInputStream(), rutaDestino, StandardCopyOption.REPLACE_EXISTING);

        return creado;
    }

    @Transactional
    public void eliminar(Integer id) {
        Cementerio cem = cementerioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cementerio no encontrado"));

        String usernameActual = authenticationFacade.getAuthenticatedUser().getUsername();

        if (!cem.getGestor().getUser().getUsername().equals(usernameActual)) {
            throw new RuntimeException("No tienes permiso para eliminar este cementerio.");
        }

        cementerioRepository.delete(cem);
    }
}
