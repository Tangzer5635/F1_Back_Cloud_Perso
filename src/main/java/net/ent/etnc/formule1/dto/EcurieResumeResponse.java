package net.ent.etnc.formule1.dto;

/**
 * Version allégée d'une écurie, imbriquée dans la réponse d'un pilote.
 * Évite les boucles infinies écurie -> pilotes -> écurie à la sérialisation.
 */
public record EcurieResumeResponse(
        Long id,
        String nom,
        String couleur
) {
}
