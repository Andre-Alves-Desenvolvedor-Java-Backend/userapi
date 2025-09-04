package com.andrealves.userapi.security;

import com.andrealves.userapi.model.Usuario;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class TokenService {

    private static final long EXPIRATION = 1000 * 60 * 60 * 24; // 24h
    private static final Key CHAVE = Keys.hmacShaKeyFor("minha-chave-secreta-de-256-bits-minha-chave".getBytes());

    // Gera o token JWT
    public String gerarToken(Usuario usuario) {
        return Jwts.builder()
                .setSubject(usuario.getLogin())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(CHAVE, SignatureAlgorithm.HS256)
                .compact();
    }

    // Valida e retorna o login do usuário (subject)
    public String validarToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(CHAVE)
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject();
    }
}

