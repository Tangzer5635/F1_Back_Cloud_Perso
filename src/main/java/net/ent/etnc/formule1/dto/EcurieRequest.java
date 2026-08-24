package net.ent.etnc.formule1.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import net.ent.etnc.formule1.models.enumeration.Pays;

public record EcurieRequest(

        @NotBlank(message = "Le nom de l'écurie est obligatoire")
        @Size(max = 60, message = "Le nom ne doit pas dépasser 60 caractères")
        String nom,

        @NotBlank(message = "Le nom complet de l'écurie est obligatoire")
        @Size(max = 120, message = "Le nom complet ne doit pas dépasser 120 caractères")
        String nomComplet,

        @NotBlank(message = "Le motoriste est obligatoire")
        @Size(max = 60, message = "Le motoriste ne doit pas dépasser 60 caractères")
        String motoriste,

        @NotNull(message = "Le pays de l'écurie est obligatoire")
        Pays pays,

        @NotBlank(message = "La couleur est obligatoire")
        @Pattern(
                regexp = "^#([0-9a-fA-F]{6})$",
                message = "La couleur doit être au format hexadécimal, par exemple #FF8000"
        )
        String couleur,

        @NotNull(message = "L'année d'arrivée est obligatoire")
        @Min(value = 1950, message = "La Formule 1 n'existe que depuis 1950")
        @Max(value = 2100, message = "L'année d'arrivée est invalide")
        Integer anneeArrivee,

        @NotNull(message = "Le nombre de titres constructeurs est obligatoire")
        @PositiveOrZero(message = "Le nombre de titres ne peut pas être négatif")
        Integer titresConstructeurs

) {
}
