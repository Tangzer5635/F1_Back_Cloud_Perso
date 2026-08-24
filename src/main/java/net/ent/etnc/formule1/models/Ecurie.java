package net.ent.etnc.formule1.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import net.ent.etnc.formule1.models.enumeration.Pays;
import org.springframework.data.jpa.domain.AbstractPersistable;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "ecurie",
        uniqueConstraints = @UniqueConstraint(
                columnNames = "nom",
                name = "ecurie__nom__uk"
        )
)
@Getter
@Setter
@EqualsAndHashCode(callSuper = false, of = "nom")
@ToString(callSuper = true, of = {"nom", "motoriste"})
public class Ecurie extends AbstractPersistable<Long> {

    @NotBlank(message = "Le nom de l'écurie est obligatoire")
    @Size(max = 60, message = "Le nom ne doit pas dépasser 60 caractères")
    @Column(name = "nom", nullable = false, length = 60)
    private String nom;

    @NotBlank(message = "Le nom complet de l'écurie est obligatoire")
    @Size(max = 120, message = "Le nom complet ne doit pas dépasser 120 caractères")
    @Column(name = "nom_complet", nullable = false, length = 120)
    private String nomComplet;

    @NotBlank(message = "Le motoriste est obligatoire")
    @Size(max = 60)
    @Column(name = "motoriste", nullable = false, length = 60)
    private String motoriste;

    @NotNull(message = "Le pays de l'écurie est obligatoire")
    @Enumerated(EnumType.STRING)
    @Column(name = "pays", nullable = false, length = 30)
    private Pays pays;

    /** Couleur officielle, au format hexadécimal (#RRGGBB). Sert d'identité visuelle côté front. */
    @NotBlank(message = "La couleur est obligatoire")
    @Pattern(
            regexp = "^#([0-9a-fA-F]{6})$",
            message = "La couleur doit être au format hexadécimal, par exemple #FF8000"
    )
    @Column(name = "couleur", nullable = false, length = 7)
    private String couleur;

    @NotNull(message = "L'année d'arrivée est obligatoire")
    @Min(value = 1950, message = "La Formule 1 n'existe que depuis 1950")
    @Max(value = 2100, message = "L'année d'arrivée est invalide")
    @Column(name = "annee_arrivee", nullable = false)
    private Integer anneeArrivee;

    @NotNull(message = "Le nombre de titres constructeurs est obligatoire")
    @PositiveOrZero(message = "Le nombre de titres ne peut pas être négatif")
    @Column(name = "titres_constructeurs", nullable = false)
    private Integer titresConstructeurs = 0;

    @OneToMany(mappedBy = "ecurie")
    @OrderBy("numero ASC")
    private List<Pilote> pilotes = new ArrayList<>();
}
