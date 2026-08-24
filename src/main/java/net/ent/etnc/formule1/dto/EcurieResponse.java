package net.ent.etnc.formule1.dto;

public record EcurieResponse(
        Long id,
        String nom,
        String nomComplet,
        String motoriste,
        String pays,
        String paysLibelle,
        String drapeau,
        String couleur,
        Integer anneeArrivee,
        Integer titresConstructeurs,
        int nombrePilotes
) {
}
