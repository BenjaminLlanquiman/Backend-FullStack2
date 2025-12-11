package com.example.Registro_usuarios.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Registro_usuarios.dto.AuthResponse;
import com.example.Registro_usuarios.dto.LoginRequest;
import com.example.Registro_usuarios.security.JwtUtil;
import com.example.Registro_usuarios.security.UsuarioPrincipal;


@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
     @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.correo(), request.password())
            );

            UsuarioPrincipal usuarioPrincipal = (UsuarioPrincipal) auth.getPrincipal();
            String token = jwtUtil.generateToken(usuarioPrincipal);

            return ResponseEntity.ok(new AuthResponse(token, "Bearer", jwtUtil.getExpirationMs()));
        } catch(BadCredentialsException e) {
            return ResponseEntity.status(401).body("Credenciales inválidas");
        }
    }
}
