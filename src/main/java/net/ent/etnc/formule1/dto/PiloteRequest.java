package net.ent.etnc.formule1.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import net.ent.etnc.formule1.models.enumeration.Pays;

import java.time.LocalDate;

public record PiloteRequest(

        @NotBlank(message = "Le nom du pilote est obligatoire")
        @Size(max = 60, message = "Le nom ne doit pas dépasser 60 caractères")
        String nom,

        @NotBlank(message = "Le prénom du pilote est obligatoire")
        @Size(max = 60, message = "Le prénom ne doit pas dépasser 60 caractères")
        String prenom,

        @NotNull(message = "Le numéro de course est obligatoire")
        @Min(value = 1, message = "Le numéro de course doit être compris entre 1 et 99")
        @Max(value = 99, message = "Le numéro de course doit être compris entre 1 et 99")
        Integer numero,

        @NotNull(message = "La nationalité est obligatoire")
        Pays nationalite,

        @NotNull(message = "La date de naissance est obligatoire")
        @Past(message = "La date de naissance doit être dans le passé")
        LocalDate dateNaissance,

        @PositiveOrZero(message = "Le nombre de victoires ne peut pas être négatif")
        Integer victoires,

        @PositiveOrZero(message = "Le nombre de titres ne peut pas être négatif")
        Integer titres,

        /** Facultatif : null = pilote sans baquet. */
        Long ecurieId

) {
}
