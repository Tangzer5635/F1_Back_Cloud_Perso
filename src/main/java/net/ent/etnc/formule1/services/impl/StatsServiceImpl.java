package net.ent.etnc.formule1.services.impl;

import net.ent.etnc.formule1.dto.PiloteResponse;
import net.ent.etnc.formule1.dto.RepartitionResponse;
import net.ent.etnc.formule1.dto.StatsResponse;
import net.ent.etnc.formule1.mappers.PiloteMapper;
import net.ent.etnc.formule1.models.Pilote;
import net.ent.etnc.formule1.repositories.EcurieRepository;
import net.ent.etnc.formule1.repositories.PiloteRepository;
import net.ent.etnc.formule1.services.StatsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
public class StatsServiceImpl implements StatsService {

    private final PiloteRepository piloteRepository;
    private final EcurieRepository ecurieRepository;

    public StatsServiceImpl(
            PiloteRepository piloteRepository,
            EcurieRepository ecurieRepository
    ) {
        this.piloteRepository = piloteRepository;
        this.ecurieRepository = ecurieRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public StatsResponse calculer() {

        List<Pilote> pilotes = piloteRepository.findAllByOrderByNumeroAsc();

        double ageMoyen = pilotes.stream()
                .map(Pilote::getAge)
                .filter(age -> age != null)
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0d);

        PiloteResponse plusJeune = pilotes.stream()
                .filter(pilote -> pilote.getDateNaissance() != null)
                .max(Comparator.comparing(Pilote::getDateNaissance))
                .map(PiloteMapper::versResponse)
                .orElse(null);

        PiloteResponse plusExperimente = pilotes.stream()
                .filter(pilote -> pilote.getDateNaissance() != null)
                .min(Comparator.comparing(Pilote::getDateNaissance))
                .map(PiloteMapper::versResponse)
                .orElse(null);

        long nationalites = pilotes.stream()
                .map(Pilote::getNationalite)
                .distinct()
                .count();

        List<RepartitionResponse> repartition = ecurieRepository.findAllByOrderByNomAsc()
                .stream()
                .map(ecurie -> new RepartitionResponse(
                        ecurie.getNom(),
                        ecurie.getCouleur(),
                        ecurie.getPilotes() == null ? 0L : ecurie.getPilotes().size()
                ))
                .toList();

        return new StatsResponse(
                pilotes.size(),
                ecurieRepository.count(),
                nationalites,
                Math.round(ageMoyen * 10d) / 10d,
                plusJeune,
                plusExperimente,
                repartition
        );
    }
}
