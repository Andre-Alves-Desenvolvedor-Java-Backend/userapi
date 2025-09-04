package com.andrealves.userapi.controller;

import com.andrealves.userapi.dto.LoginRequestDTO;
import com.andrealves.userapi.dto.LoginResponseDTO;
import com.andrealves.userapi.model.Usuario;
import com.andrealves.userapi.repository.UsuarioRepository;
import com.andrealves.userapi.security.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO dto) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByLogin(dto.getLogin());

        if (usuarioOpt.isEmpty() || !passwordEncoder.matches(dto.getSenha(), usuarioOpt.get().getSenha())) {
            return ResponseEntity.status(401).build(); // Unauthorized
        }

        String token = tokenService.gerarToken(usuarioOpt.get());
        return ResponseEntity.ok(new LoginResponseDTO(token));
    }
}
