package com.mathyas.apirest.utils;

import com.mathyas.apirest.models.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;

@Component // Indica que esta clase es un componente gestionado por Spring que puede ser inyectado en otros lugares
public class JwtUtil {

    private final SecretKey key = Keys.hmacShaKeyFor(
            "7b8db88ee942a8ea3a96ff047daa111e0064f2d259b488941c0a5ce244fda299".getBytes(StandardCharsets.UTF_8));


    //esta funcion genera el token jwt
    public String generateToken(User user) {
        long expirationTime = 1000 * 60 * 60 * 24; // 1 día en milisegundos
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expirationTime);
        return Jwts.builder()
                .setSubject(user.getEmail())
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(key)
                .compact();
    }
    //esta funcion obtiene los claims del token jwt, los claims son los datos que se guardan en el token
    public Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
    //esta funcion extrae el username del token jwt
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }
    //esta funcion verifica si el token jwt ha expirado
    public boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }
    //esta funcion verifica si el token jwt es valido, el UserDetails es una interfaz que representa un usuario en spring security que se crea desde el servicio de usuarios
    public boolean IsTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);//extrae el username del token
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));//verifica que el username del token sea igual al username del usuario y que el token no haya expirado
    }

}
