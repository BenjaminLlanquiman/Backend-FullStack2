package com.example.Registro_usuarios.security;

import java.util.Date;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;


@Component
public class JwtUtil {
    private final SecretKey jwtSecret;
    public JwtUtil(){

        String secretString = "UnaClaveSecretaSuperSegurisimaDeAlMenos32Caracteres!";
        this.jwtSecret = Keys.hmacShaKeyFor(secretString.getBytes());
    }
    @Value("${jwt.expiration-ms}")
    private long jwtExpirationMs;
    public String generateToken(UsuarioPrincipal usuario){

        Date hoy = new Date();
        Date expiracion = new Date(hoy.getTime()+ jwtExpirationMs);

        return Jwts.builder()
            .setSubject(usuario.getUsername())
            .claim("roles", usuario.getAuthorities().stream().map(Object::toString).toList())
            .claim("userId", usuario.getId())
            .setIssuedAt(hoy)
            .setExpiration(expiracion)
            .signWith(jwtSecret)
            .compact();
    }

    public boolean validateToken(String token){
        try {
            Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token);
            return true;
        } catch(JwtException | IllegalArgumentException e){
            return false;
        }
    }
    public String getUsernameFromToken(String token){
        return getClaimFromToken(token, Claims::getSubject);
    }
    public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
        Claims claims = Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token).getBody();

        return claimsResolver.apply(claims);
    }
    public long getExpirationMs() {
        return jwtExpirationMs;
    }
}
