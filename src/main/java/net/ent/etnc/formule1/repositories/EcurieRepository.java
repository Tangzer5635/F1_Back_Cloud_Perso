package net.ent.etnc.formule1.repositories;

import net.ent.etnc.formule1.models.Ecurie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EcurieRepository extends JpaRepository<Ecurie, Long> {

    Optional<Ecurie> findByNomIgnoreCase(String nom);

    List<Ecurie> findAllByOrderByNomAsc();
}
