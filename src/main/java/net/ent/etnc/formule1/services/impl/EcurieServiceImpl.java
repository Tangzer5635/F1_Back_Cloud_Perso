package net.ent.etnc.formule1.services.impl;

import net.ent.etnc.formule1.dto.EcurieRequest;
import net.ent.etnc.formule1.dto.EcurieResponse;
import net.ent.etnc.formule1.dto.PiloteResponse;
import net.ent.etnc.formule1.exceptions.ConflitException;
import net.ent.etnc.formule1.exceptions.RessourceIntrouvableException;
import net.ent.etnc.formule1.mappers.EcurieMapper;
import net.ent.etnc.formule1.mappers.PiloteMapper;
import net.ent.etnc.formule1.models.Ecurie;
import net.ent.etnc.formule1.repositories.EcurieRepository;
import net.ent.etnc.formule1.repositories.PiloteRepository;
import net.ent.etnc.formule1.services.EcurieService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Transactional
public class EcurieServiceImpl implements EcurieService {

    private final EcurieRepository ecurieRepository;
    private final PiloteRepository piloteRepository;

    public EcurieServiceImpl(
            EcurieRepository ecurieRepository,
            PiloteRepository piloteRepository
    ) {
        this.ecurieRepository = ecurieRepository;
        this.piloteRepository = piloteRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<EcurieResponse> findAll() {

        return ecurieRepository.findAllByOrderByNomAsc()
                .stream()
                .map(EcurieMapper::versResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EcurieResponse findById(Long id) {
        return EcurieMapper.versResponse(charger(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PiloteResponse> findPilotes(Long id) {

        return charger(id).getPilotes()
                .stream()
                .map(PiloteMapper::versResponse)
                .toList();
    }

    @Override
    public EcurieResponse creer(EcurieRequest request) {

        verifierUnicite(request, null);

        Ecurie ecurie = new Ecurie();
        EcurieMapper.appliquer(request, ecurie);

        return EcurieMapper.versResponse(ecurieRepository.save(ecurie));
    }

    @Override
    public EcurieResponse modifier(Long id, EcurieRequest request) {

        Ecurie ecurie = charger(id);

        verifierUnicite(request, id);

        EcurieMapper.appliquer(request, ecurie);

        return EcurieMapper.versResponse(ecurieRepository.save(ecurie));
    }

    @Override
    public void supprimer(Long id) {

        Ecurie ecurie = charger(id);

        long pilotesRattaches = piloteRepository.countByEcurieId(id);

        // Supprimer l'écurie laisserait ses pilotes orphelins sans avertissement :
        // on demande explicitement de les réaffecter d'abord.
        if (pilotesRattaches > 0) {
            throw new ConflitException(
                    "L'écurie " + ecurie.getNom() + " compte encore " + pilotesRattaches
                            + " pilote(s). Réaffectez-les avant de la supprimer."
            );
        }

        ecurieRepository.delete(ecurie);
    }

    private Ecurie charger(Long id) {
        return ecurieRepository.findById(id)
                .orElseThrow(() -> RessourceIntrouvableException.ecurie(id));
    }

    private void verifierUnicite(EcurieRequest request, Long idCourant) {

        ecurieRepository.findByNomIgnoreCase(request.nom().trim())
                .filter(existante -> !Objects.equals(existante.getId(), idCourant))
                .ifPresent(existante -> {
                    throw new ConflitException(
                            "Une écurie nommée " + request.nom().trim() + " existe déjà."
                    );
                });
    }
}
