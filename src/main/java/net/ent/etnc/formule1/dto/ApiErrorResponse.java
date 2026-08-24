package net.ent.etnc.formule1.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.Map;

/**
 * Format unique de toutes les erreurs de l'API :
 * le front n'a donc qu'une seule structure à savoir lire.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiErrorResponse(
        Instant timestamp,
        int status,
        String erreur,
        String message,
        Map<String, String> champs
) {

    public static ApiErrorResponse of(int status, String erreur, String message) {
        return new ApiErrorResponse(Instant.now(), status, erreur, message, null);
    }

    public static ApiErrorResponse of(int status, String erreur, String message, Map<String, String> champs) {
        return new ApiErrorResponse(Instant.now(), status, erreur, message, champs);
    }
}
