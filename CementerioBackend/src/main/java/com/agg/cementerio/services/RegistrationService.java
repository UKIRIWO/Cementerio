package com.agg.cementerio.services;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.agg.cementerio.dto.RegisterClienteDTO;
import com.agg.cementerio.dto.RegisterGestorDTO;
import com.agg.cementerio.entities.Cliente;
import com.agg.cementerio.entities.Gestor;
import com.agg.cementerio.entities.Rol;
import com.agg.cementerio.entities.User;
import com.agg.cementerio.repositories.ClienteRepository;
import com.agg.cementerio.repositories.GestorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final UserService userService;
    private final ClienteRepository clienteRepository;
    private final GestorRepository gestorRepository;

    public Cliente registrarCliente(RegisterClienteDTO dto) {
        validarCliente(dto);

        User user = new User();
        Rol rol = new Rol();
        rol.setNombre("CLIENTE");
        user.setRol(rol);
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        User creado = userService.registerUser(user);

        Cliente cliente = new Cliente();
        cliente.setUser(creado);
        cliente.setNombre(dto.getNombre());
        cliente.setApellido1(dto.getApellido1());
        cliente.setApellido2(dto.getApellido2());
        cliente.setTelefono(dto.getTelefono());
        cliente.setFechaAlta(LocalDate.now());

        return clienteRepository.save(cliente);
    }

    public Gestor registrarGestor(RegisterGestorDTO dto) {
        validarGestor(dto);

        User user = new User();
        Rol rol = new Rol();
        rol.setNombre("GESTOR");
        user.setRol(rol);
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        User creado = userService.registerUser(user);

        Gestor gestor = new Gestor();
        gestor.setUser(creado);
        gestor.setNombre(dto.getNombre());
        gestor.setDireccion(dto.getDireccion());
        gestor.setTelefono(dto.getTelefono());
        gestor.setPersonaContacto(dto.getPersonaContacto());
        gestor.setEmailContacto(dto.getEmailContacto());

        return gestorRepository.save(gestor);
    }

    private void validarCliente(RegisterClienteDTO dto) {
        if (dto.getUsername() == null || dto.getUsername().isBlank()) {
            throw new RuntimeException("Username requerido");
        }
        if (dto.getEmail() == null || dto.getEmail().isBlank()) {
            throw new RuntimeException("Email requerido");
        }
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new RuntimeException("Password requerido");
        }
        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            throw new RuntimeException("Nombre requerido");
        }
        if (dto.getApellido1() == null || dto.getApellido1().isBlank()) {
            throw new RuntimeException("Apellido requerido");
        }
    }

    private void validarGestor(RegisterGestorDTO dto) {
        if (dto.getUsername() == null || dto.getUsername().isBlank()) {
            throw new RuntimeException("Username requerido");
        }
        if (dto.getEmail() == null || dto.getEmail().isBlank()) {
            throw new RuntimeException("Email requerido");
        }
        if (dto.getPassword() == null || dto.getPassword().isBlank()) {
            throw new RuntimeException("Password requerido");
        }
        if (dto.getNombre() == null || dto.getNombre().isBlank()) {
            throw new RuntimeException("Nombre requerido");
        }
        if (dto.getDireccion() == null || dto.getDireccion().isBlank()) {
            throw new RuntimeException("Dirección requerida");
        }
        if (dto.getEmailContacto() == null || dto.getEmailContacto().isBlank()) {
            throw new RuntimeException("Email de contacto requerido");
        }
    }
}
