package net.ent.etnc.formule1.dto;

import java.time.LocalDate;

public record PiloteResponse(
        Long id,
        String nom,
        String prenom,
        Integer numero,
        String nationalite,
        String nationaliteLibelle,
        String drapeau,
        LocalDate dateNaissance,
        Integer age,
        Integer victoires,
        Integer titres,
        EcurieResumeResponse ecurie
) {
}
