package net.ent.etnc.formule1.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import net.ent.etnc.formule1.models.enumeration.Role;
import org.springframework.data.jpa.domain.AbstractPersistable;

@Entity
@Table(
        name = "utilisateur",
        uniqueConstraints = @UniqueConstraint(
                columnNames = "username",
                name = "utilisateur__username__uk"
        )
)
@Getter
@Setter
@EqualsAndHashCode(callSuper = false, of = "username")
@ToString(callSuper = true, of = {"username", "role"})
public class Utilisateur extends AbstractPersistable<Long> {

    @NotBlank
    @Column(name = "username", nullable = false, length = 60)
    private String username;

    /** Toujours stocké haché (BCrypt). Jamais renvoyé par l'API. */
    @NotBlank
    @Column(name = "password", nullable = false)
    private String password;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 20)
    private Role role = Role.USER;
}
