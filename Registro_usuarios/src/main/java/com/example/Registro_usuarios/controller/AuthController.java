package com.example.Registro_usuarios.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.example.Registro_usuarios.dto.LoginRequest;
import com.example.Registro_usuarios.security.JwtUtil;
import com.example.Registro_usuarios.security.UsuarioPrincipal;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    // 🔐 LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequest request,
            HttpServletResponse response
    ) {
        try {
            Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    request.correo(),
                    request.password()
                )
            );

            UsuarioPrincipal usuario =
                    (UsuarioPrincipal) auth.getPrincipal();

            String token = jwtUtil.generateToken(usuario);

            Cookie cookie = new Cookie("token", token);
            cookie.setHttpOnly(true);
            cookie.setSecure(false); // true solo en HTTPS
            cookie.setPath("/");
            cookie.setMaxAge((int) (jwtUtil.getExpirationMs() / 1000));

            response.addCookie(cookie);

            return ResponseEntity.ok(
                Map.of(
                    "message", "Login exitoso"
                )
            );

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401)
                    .body("Credenciales inválidas");
        }
    }

    // 👤 QUIÉN SOY
    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication authentication) {

        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).build();
        }

        UsuarioPrincipal user =
                (UsuarioPrincipal) authentication.getPrincipal();

        return ResponseEntity.ok(
            Map.of(
                "correo", user.getUsername(),
                "roles", user.getAuthorities()
            )
        );
    }

    // 🚪 LOGOUT
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletResponse response) {

        Cookie cookie = new Cookie("token", "");
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(0); // 🔥 borrar cookie

        response.addCookie(cookie);

        return ResponseEntity.ok(
            Map.of("message", "Logout exitoso")
        );
    }
}
