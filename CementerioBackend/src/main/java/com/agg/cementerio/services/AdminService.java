package com.agg.cementerio.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.agg.cementerio.dto.AdminCementerioDTO;
import com.agg.cementerio.dto.AdminClienteDTO;
import com.agg.cementerio.dto.AdminGestorDTO;
import com.agg.cementerio.entities.Cementerio;
import com.agg.cementerio.entities.Cliente;
import com.agg.cementerio.entities.Gestor;
import com.agg.cementerio.entities.Localidad;
import com.agg.cementerio.entities.Rol;
import com.agg.cementerio.entities.User;
import com.agg.cementerio.repositories.CementerioRepository;
import com.agg.cementerio.repositories.ClienteRepository;
import com.agg.cementerio.repositories.GestorRepository;
import com.agg.cementerio.repositories.LocalidadRepository;
import com.agg.cementerio.repositories.RolRepository;
import com.agg.cementerio.repositories.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final GestorRepository gestorRepository;
    private final ClienteRepository clienteRepository;
    private final CementerioRepository cementerioRepository;
    private final LocalidadRepository localidadRepository;
    private final UserRepository userRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public List<AdminGestorDTO> listarGestores() {
        return gestorRepository.findAll().stream().map(this::mapGestor).toList();
    }

    public List<AdminClienteDTO> listarClientes() {
        return clienteRepository.findAll().stream().map(this::mapCliente).toList();
    }

    public List<AdminCementerioDTO> listarCementerios() {
        return cementerioRepository.findAll().stream().map(this::mapCementerio).toList();
    }

    @Transactional
    public AdminGestorDTO crearGestor(AdminGestorDTO dto) {
        validarCredenciales(dto);
        User user = crearUsuario(dto.getUsername(), dto.getEmail(), dto.getPassword(), "GESTOR");

        Gestor gestor = new Gestor();
        gestor.setUser(user);
        gestor.setNombre(dto.getNombre());
        gestor.setDireccion(dto.getDireccion());
        gestor.setTelefono(dto.getTelefono());
        gestor.setPersonaContacto(dto.getPersonaContacto());
        gestor.setEmailContacto(dto.getEmailContacto());

        return mapGestor(gestorRepository.save(gestor));
    }

    @Transactional
    public AdminGestorDTO actualizarGestor(Integer id, AdminGestorDTO dto) {
        Gestor gestor = gestorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gestor no encontrado"));

        gestor.setNombre(dto.getNombre());
        gestor.setDireccion(dto.getDireccion());
        gestor.setTelefono(dto.getTelefono());
        gestor.setPersonaContacto(dto.getPersonaContacto());
        gestor.setEmailContacto(dto.getEmailContacto());

        actualizarUsuario(gestor.getUser(), dto.getUsername(), dto.getEmail(), dto.getPassword());
        return mapGestor(gestorRepository.save(gestor));
    }

    @Transactional
    public void eliminarGestor(Integer id) {
        Gestor gestor = gestorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gestor no encontrado"));
        User user = gestor.getUser();
        gestorRepository.delete(gestor);
        if (user != null) {
            userRepository.deleteById(user.getId().longValue());
        }
    }

    @Transactional
    public AdminClienteDTO crearCliente(AdminClienteDTO dto) {
        validarCredenciales(dto);
        User user = crearUsuario(dto.getUsername(), dto.getEmail(), dto.getPassword(), "CLIENTE");

        Cliente cliente = new Cliente();
        cliente.setUser(user);
        cliente.setNombre(dto.getNombre());
        cliente.setApellido1(dto.getApellido1());
        cliente.setApellido2(dto.getApellido2());
        cliente.setTelefono(dto.getTelefono());
        cliente.setFechaAlta(dto.getFechaAlta() != null ? dto.getFechaAlta() : LocalDate.now());

        return mapCliente(clienteRepository.save(cliente));
    }

    @Transactional
    public AdminClienteDTO actualizarCliente(Integer id, AdminClienteDTO dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        cliente.setNombre(dto.getNombre());
        cliente.setApellido1(dto.getApellido1());
        cliente.setApellido2(dto.getApellido2());
        cliente.setTelefono(dto.getTelefono());
        if (dto.getFechaAlta() != null) {
            cliente.setFechaAlta(dto.getFechaAlta());
        }

        actualizarUsuario(cliente.getUser(), dto.getUsername(), dto.getEmail(), dto.getPassword());
        return mapCliente(clienteRepository.save(cliente));
    }

    @Transactional
    public void eliminarCliente(Integer id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        User user = cliente.getUser();
        clienteRepository.delete(cliente);
        if (user != null) {
            userRepository.deleteById(user.getId().longValue());
        }
    }

    @Transactional
    public AdminCementerioDTO crearCementerio(AdminCementerioDTO dto) {
        Gestor gestor = gestorRepository.findById(dto.getIdGestor())
                .orElseThrow(() -> new RuntimeException("Gestor no encontrado"));
        Localidad localidad = localidadRepository.findById(dto.getIdLocalidad())
                .orElseThrow(() -> new RuntimeException("Localidad no encontrada"));

        Cementerio cem = new Cementerio();
        cem.setNombre(dto.getNombre());
        cem.setDireccion(dto.getDireccion());
        cem.setMaxNichos(dto.getMaxNichos());
        cem.setAnosMaxConcesion(dto.getAnosMaxConcesion());
        cem.setMinAnosExhumar(dto.getMinAnosExhumar());
        cem.setPosibilidadRenovacion(dto.getPosibilidadRenovacion());
        cem.setGestor(gestor);
        cem.setLocalidad(localidad);

        return mapCementerio(cementerioRepository.save(cem));
    }

    @Transactional
    public AdminCementerioDTO actualizarCementerio(Integer id, AdminCementerioDTO dto) {
        Cementerio cem = cementerioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cementerio no encontrado"));

        cem.setNombre(dto.getNombre());
        cem.setDireccion(dto.getDireccion());
        cem.setMaxNichos(dto.getMaxNichos());
        cem.setAnosMaxConcesion(dto.getAnosMaxConcesion());
        cem.setMinAnosExhumar(dto.getMinAnosExhumar());
        cem.setPosibilidadRenovacion(dto.getPosibilidadRenovacion());

        if (dto.getIdGestor() != null) {
            Gestor gestor = gestorRepository.findById(dto.getIdGestor())
                    .orElseThrow(() -> new RuntimeException("Gestor no encontrado"));
            cem.setGestor(gestor);
        }
        if (dto.getIdLocalidad() != null) {
            Localidad localidad = localidadRepository.findById(dto.getIdLocalidad())
                    .orElseThrow(() -> new RuntimeException("Localidad no encontrada"));
            cem.setLocalidad(localidad);
        }

        return mapCementerio(cementerioRepository.save(cem));
    }

    @Transactional
    public void eliminarCementerio(Integer id) {
        Cementerio cem = cementerioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cementerio no encontrado"));
        cementerioRepository.delete(cem);
    }

    @Transactional
    public void eliminarUsuario(Integer id) {
        userRepository.deleteById(id.longValue());
    }

    private AdminGestorDTO mapGestor(Gestor gestor) {
        AdminGestorDTO dto = new AdminGestorDTO();
        dto.setId(gestor.getId());
        dto.setNombre(gestor.getNombre());
        dto.setDireccion(gestor.getDireccion());
        dto.setTelefono(gestor.getTelefono());
        dto.setPersonaContacto(gestor.getPersonaContacto());
        dto.setEmailContacto(gestor.getEmailContacto());

        if (gestor.getUser() != null) {
            dto.setUserId(gestor.getUser().getId());
            dto.setUsername(gestor.getUser().getUsername());
            dto.setEmail(gestor.getUser().getEmail());
        }
        return dto;
    }

    private AdminClienteDTO mapCliente(Cliente cliente) {
        AdminClienteDTO dto = new AdminClienteDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setApellido1(cliente.getApellido1());
        dto.setApellido2(cliente.getApellido2());
        dto.setTelefono(cliente.getTelefono());
        dto.setFechaAlta(cliente.getFechaAlta());

        if (cliente.getUser() != null) {
            dto.setUserId(cliente.getUser().getId());
            dto.setUsername(cliente.getUser().getUsername());
            dto.setEmail(cliente.getUser().getEmail());
        }
        return dto;
    }

    private AdminCementerioDTO mapCementerio(Cementerio cem) {
        AdminCementerioDTO dto = new AdminCementerioDTO();
        dto.setId(cem.getId());
        dto.setNombre(cem.getNombre());
        dto.setDireccion(cem.getDireccion());
        dto.setMaxNichos(cem.getMaxNichos());
        dto.setAnosMaxConcesion(cem.getAnosMaxConcesion());
        dto.setMinAnosExhumar(cem.getMinAnosExhumar());
        dto.setPosibilidadRenovacion(cem.getPosibilidadRenovacion());

        if (cem.getGestor() != null) {
            dto.setIdGestor(cem.getGestor().getId());
            dto.setNombreGestor(cem.getGestor().getNombre());
        }
        if (cem.getLocalidad() != null) {
            dto.setIdLocalidad(cem.getLocalidad().getId());
            dto.setNombreLocalidad(cem.getLocalidad().getNombre());
        }
        return dto;
    }

    private void validarCredenciales(AdminGestorDTO dto) {
        if (dto.getUsername() == null || dto.getUsername().isBlank()) {
            throw new RuntimeException("Username requerido");
        }
        if (dto.getEmail() == null || dto.getEmail().isBlank()) {
            throw new RuntimeException("Email requerido");
        }
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new RuntimeException("Password requerido");
        }
    }

    private void validarCredenciales(AdminClienteDTO dto) {
        if (dto.getUsername() == null || dto.getUsername().isBlank()) {
            throw new RuntimeException("Username requerido");
        }
        if (dto.getEmail() == null || dto.getEmail().isBlank()) {
            throw new RuntimeException("Email requerido");
        }
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new RuntimeException("Password requerido");
        }
    }

    private User crearUsuario(String username, String email, String password, String rolNombre) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username ya existe");
        }
        Rol rol = rolRepository.findByNombre(rolNombre)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRol(rol);
        return userRepository.save(user);
    }

    private void actualizarUsuario(User user, String username, String email, String password) {
        if (user == null) return;
        if (username != null && !username.isBlank()) {
            user.setUsername(username);
        }
        if (email != null && !email.isBlank()) {
            user.setEmail(email);
        }
        if (password != null && !password.isBlank()) {
            user.setPassword(passwordEncoder.encode(password));
        }
        userRepository.save(user);
    }
}
