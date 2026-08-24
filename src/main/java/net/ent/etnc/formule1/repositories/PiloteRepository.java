package net.ent.etnc.formule1.repositories;

import net.ent.etnc.formule1.models.Pilote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PiloteRepository extends JpaRepository<Pilote, Long> {

    Optional<Pilote> findByNumero(Integer numero);

    Optional<Pilote> findByNomIgnoreCaseAndPrenomIgnoreCase(String nom, String prenom);

    List<Pilote> findAllByOrderByNumeroAsc();

    long countByEcurieId(Long ecurieId);
}
