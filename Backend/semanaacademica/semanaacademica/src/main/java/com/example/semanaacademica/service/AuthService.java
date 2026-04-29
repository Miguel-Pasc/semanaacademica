package com.example.semanaacademica.service;

import com.example.semanaacademica.dto.AuthDTO;
import com.example.semanaacademica.model.Usuario;
import com.example.semanaacademica.model.Usuario.Rol;
import com.example.semanaacademica.repository.UsuarioRepository;
import com.example.semanaacademica.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    // ─── LOGIN ───────────────────────────────────────────────────────────────

    public AuthDTO.LoginResponse login(AuthDTO.LoginRequest request) {
        // Autentica email y contraseña (lanza excepción si falla)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        // Si llegó aquí, las credenciales son correctas
        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        String token = jwtService.generarToken(usuario);

        return AuthDTO.LoginResponse.builder()
                .token(token)
                .tipo("Bearer")
                .email(usuario.getEmail())
                .nombre(usuario.getNombre())
                .rol(usuario.getRol().name())
                .build();
    }

    // ─── REGISTRO ────────────────────────────────────────────────────────────
    // Este endpoint lo usará el admin para crear otros usuarios

    public AuthDTO.LoginResponse registrar(AuthDTO.RegisterRequest request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El email ya está registrado: " + request.getEmail());
        }

        Usuario usuario = Usuario.builder()
                .nombre(request.getNombre())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .rol(Rol.valueOf(request.getRol().toUpperCase()))
                .build();

        usuarioRepository.save(usuario);
        String token = jwtService.generarToken(usuario);

        return AuthDTO.LoginResponse.builder()
                .token(token)
                .tipo("Bearer")
                .email(usuario.getEmail())
                .nombre(usuario.getNombre())
                .rol(usuario.getRol().name())
                .build();
    }
}
