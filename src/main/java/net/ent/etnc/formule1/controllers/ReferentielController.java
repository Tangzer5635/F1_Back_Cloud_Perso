package net.ent.etnc.formule1.controllers;

import net.ent.etnc.formule1.dto.PaysResponse;
import net.ent.etnc.formule1.dto.StatsResponse;
import net.ent.etnc.formule1.models.enumeration.Pays;
import net.ent.etnc.formule1.services.StatsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Données de référence servies par l'API pour éviter de les recopier dans le front :
 * la liste des nationalités et les statistiques de la grille.
 */
@RestController
@RequestMapping("/api")
public class ReferentielController {

    private final StatsService statsService;

    public ReferentielController(StatsService statsService) {
        this.statsService = statsService;
    }

    @GetMapping("/pays")
    public List<PaysResponse> pays() {

        return Arrays.stream(Pays.values())
                .map(pays -> new PaysResponse(
                        pays.name(),
                        pays.getLibelle(),
                        pays.getDrapeau()
                ))
                .sorted(Comparator.comparing(PaysResponse::libelle))
                .toList();
    }

    @GetMapping("/stats")
    public StatsResponse stats() {
        return statsService.calculer();
    }
}
