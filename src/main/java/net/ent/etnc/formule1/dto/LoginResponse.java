package net.ent.etnc.formule1.dto;

import java.time.Instant;

public record LoginResponse(
        String token,
        String username,
        String role,
        Instant expiration
) {
}
