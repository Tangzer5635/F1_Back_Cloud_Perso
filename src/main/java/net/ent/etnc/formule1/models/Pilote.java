package net.ent.etnc.formule1.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import net.ent.etnc.formule1.models.enumeration.Pays;
import org.springframework.data.jpa.domain.AbstractPersistable;

import java.time.LocalDate;
import java.time.Period;

@Entity
@Table(
        name = "pilote",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"nom", "prenom"},
                        name = "pilote__nom_prenom__uk"
                ),
                @UniqueConstraint(
                        columnNames = "numero",
                        name = "pilote__numero__uk"
                )
        }
)
@Getter
@Setter
@EqualsAndHashCode(callSuper = false, of = {"nom", "prenom"})
@ToString(callSuper = true, of = {"numero", "nom", "prenom", "nationalite"})
public class Pilote extends AbstractPersistable<Long> {

    @NotBlank(message = "Le nom du pilote est obligatoire")
    @Size(max = 60, message = "Le nom ne doit pas dépasser 60 caractères")
    @Column(name = "nom", nullable = false, length = 60)
    private String nom;

    @NotBlank(message = "Le prénom du pilote est obligatoire")
    @Size(max = 60, message = "Le prénom ne doit pas dépasser 60 caractères")
    @Column(name = "prenom", nullable = false, length = 60)
    private String prenom;

    /** Numéro de course. La FIA autorise 1 à 99. */
    @NotNull(message = "Le numéro de course est obligatoire")
    @Min(value = 1, message = "Le numéro de course doit être compris entre 1 et 99")
    @Max(value = 99, message = "Le numéro de course doit être compris entre 1 et 99")
    @Column(name = "numero", nullable = false)
    private Integer numero;

    @NotNull(message = "La nationalité est obligatoire")
    @Enumerated(EnumType.STRING)
    @Column(name = "nationalite", nullable = false, length = 30)
    private Pays nationalite;

    @NotNull(message = "La date de naissance est obligatoire")
    @Past(message = "La date de naissance doit être dans le passé")
    @Column(name = "date_naissance", nullable = false)
    private LocalDate dateNaissance;

    @PositiveOrZero(message = "Le nombre de victoires ne peut pas être négatif")
    @Column(name = "victoires", nullable = false)
    private Integer victoires = 0;

    @PositiveOrZero(message = "Le nombre de titres ne peut pas être négatif")
    @Column(name = "titres", nullable = false)
    private Integer titres = 0;

    /** Un pilote sans écurie est un pilote de réserve : la relation reste facultative. */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ecurie_id", foreignKey = @jakarta.persistence.ForeignKey(name = "pilote__ecurie__fk"))
    private Ecurie ecurie;

    /**
     * Âge calculé à la volée : il n'est pas stocké en base, sinon il serait faux
     * dès le lendemain de l'anniversaire du pilote.
     */
    public Integer getAge() {
        if (dateNaissance == null) {
            return null;
        }

        return Period.between(dateNaissance, LocalDate.now()).getYears();
    }
}
