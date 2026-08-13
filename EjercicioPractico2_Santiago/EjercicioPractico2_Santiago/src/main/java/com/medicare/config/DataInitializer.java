package com.medicare.config;

import com.medicare.domain.Role;
import com.medicare.domain.Usuario;
import com.medicare.repository.RoleRepository;
import com.medicare.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner cargarDatos(RoleRepository roleRepository,
                                  UsuarioRepository usuarioRepository,
                                  PasswordEncoder passwordEncoder) {
        return args -> {
            for (String nombre : List.of("ADMIN", "MEDICO", "PACIENTE")) {
                if (roleRepository.findByNombre(nombre).isEmpty()) {
                    roleRepository.save(new Role(nombre));
                }
            }

            if (usuarioRepository.findByEmail("admin@medicare.com").isEmpty()) {
                Role roleAdmin = roleRepository.findByNombre("ADMIN").orElseThrow();
                Usuario admin = new Usuario();
                admin.setNombre("Administrador");
                admin.setEmail("admin@medicare.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(roleAdmin);
                usuarioRepository.save(admin);
            }

            if (usuarioRepository.findByEmail("medico@medicare.com").isEmpty()) {
                Role roleMedico = roleRepository.findByNombre("MEDICO").orElseThrow();
                Usuario medico = new Usuario();
                medico.setNombre("Dr. Médico");
                medico.setEmail("medico@medicare.com");
                medico.setPassword(passwordEncoder.encode("medico123"));
                medico.setRole(roleMedico);
                usuarioRepository.save(medico);
            }

            if (usuarioRepository.findByEmail("paciente@medicare.com").isEmpty()) {
                Role rolePaciente = roleRepository.findByNombre("PACIENTE").orElseThrow();
                Usuario paciente = new Usuario();
                paciente.setNombre("Paciente Ejemplo");
                paciente.setEmail("paciente@medicare.com");
                paciente.setPassword(passwordEncoder.encode("paciente123"));
                paciente.setRole(rolePaciente);
                usuarioRepository.save(paciente);
            }
        };
    }
}
