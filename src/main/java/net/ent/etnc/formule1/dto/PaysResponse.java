package net.ent.etnc.formule1.dto;

/**
 * Sert à alimenter le <select> des nationalités côté React
 * sans dupliquer l'enum en dur dans le front.
 */
public record PaysResponse(
        String code,
        String libelle,
        String drapeau
) {
}
