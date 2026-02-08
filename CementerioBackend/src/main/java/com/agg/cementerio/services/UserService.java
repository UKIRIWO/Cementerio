package com.agg.cementerio.services;

import com.agg.cementerio.entities.User;
import com.agg.cementerio.entities.Rol;
import com.agg.cementerio.repositories.UserRepository;

import lombok.RequiredArgsConstructor;

import com.agg.cementerio.repositories.RolRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public User registerUser(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("El nombre de usuario ya está en uso");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        String nombreRol = user.getRol().getNombre();

        Rol userRole = rolRepository.findByNombre(nombreRol)
                .orElseThrow(() -> new RuntimeException("Rol " + nombreRol + " no encontrado"));

        user.setRol(userRole);

        return userRepository.save(user);
    }
}