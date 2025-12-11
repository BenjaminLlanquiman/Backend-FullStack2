package com.example.Registro_usuarios.dto;
public record AuthResponse(String token, String type, long expiresInMs) {
}
