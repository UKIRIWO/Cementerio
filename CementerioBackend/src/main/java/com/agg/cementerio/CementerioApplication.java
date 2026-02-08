package com.agg.cementerio;

import com.agg.cementerio.entities.Rol;
import com.agg.cementerio.repositories.RolRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CementerioApplication {

    public static void main(String[] args) {
        SpringApplication.run(CementerioApplication.class, args);
    }

    @Bean
    CommandLineRunner init(RolRepository rolRepository) {
        return args -> {
            if (rolRepository.findByNombre("ADMIN").isEmpty()) {
                Rol adminRole = new Rol();
                adminRole.setNombre("ADMIN");
                rolRepository.save(adminRole);
            }

            if (rolRepository.findByNombre("CLIENTE").isEmpty()) {
                Rol userRole = new Rol();
                userRole.setNombre("CLIENTE");
                rolRepository.save(userRole);
            }

            if (rolRepository.findByNombre("GESTOR").isEmpty()) {
                Rol adminRole = new Rol();
                adminRole.setNombre("GESTOR");
                rolRepository.save(adminRole);
            }
        };
    }
}