package net.ent.etnc.formule1.services;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.List;

@Service
public class JwtService {

    private final SecretKey secretKey;
    private final long expirationEnMillisecondes;

    public JwtService(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.expiration}") long expirationEnMillisecondes
    ) {
        byte[] octets = secret.getBytes(StandardCharsets.UTF_8);

        // HS256 exige une clé de 256 bits minimum : mieux vaut échouer au démarrage
        // qu'accepter une clé trop courte et signer des jetons faibles.
        if (octets.length < 32) {
            throw new IllegalStateException(
                    "jwt.secret doit faire au moins 32 caractères (256 bits) pour HS256."
            );
        }

        this.secretKey = Keys.hmacShaKeyFor(octets);
        this.expirationEnMillisecondes = expirationEnMillisecondes;
    }

    public String generateToken(String username, String role) {

        Instant maintenant = Instant.now();
        Instant expiration = maintenant.plusMillis(expirationEnMillisecondes);

        return Jwts.builder()
                .subject(username)
                .claim("roles", List.of(role))
                .issuedAt(Date.from(maintenant))
                .expiration(Date.from(expiration))
                .signWith(secretKey, Jwts.SIG.HS256)
                .compact();
    }

    public Instant expirationDepuisMaintenant() {
        return Instant.now().plusMillis(expirationEnMillisecondes);
    }
}
