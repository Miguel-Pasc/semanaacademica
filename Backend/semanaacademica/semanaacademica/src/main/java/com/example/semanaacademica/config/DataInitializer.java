package com.example.semanaacademica.config;

import com.example.semanaacademica.model.Usuario;
import com.example.semanaacademica.model.Usuario.Rol;
import com.example.semanaacademica.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Si no existe ningún admin, crea uno por defecto al arrancar
        if (!usuarioRepository.existsByEmail("admin@gestor.com")) {
            Usuario admin = Usuario.builder()
                    .nombre("Administrador")
                    .email("admin@gestor.com")
                    .password(passwordEncoder.encode("admin123"))
                    .rol(Rol.ADMIN)
                    .build();
            usuarioRepository.save(admin);
            log.info("Admin creado por defecto -> email: admin@gestor.com | password: admin123");
            log.info("¡Cambia la contraseña del admin en producción!");
        }
    }
}
