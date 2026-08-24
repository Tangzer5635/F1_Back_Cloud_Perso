package net.ent.etnc.formule1.services.impl;

import net.ent.etnc.formule1.dto.PiloteRequest;
import net.ent.etnc.formule1.dto.PiloteResponse;
import net.ent.etnc.formule1.exceptions.ConflitException;
import net.ent.etnc.formule1.exceptions.RessourceIntrouvableException;
import net.ent.etnc.formule1.mappers.PiloteMapper;
import net.ent.etnc.formule1.models.Ecurie;
import net.ent.etnc.formule1.models.Pilote;
import net.ent.etnc.formule1.models.enumeration.Pays;
import net.ent.etnc.formule1.repositories.EcurieRepository;
import net.ent.etnc.formule1.repositories.PiloteRepository;
import net.ent.etnc.formule1.services.PiloteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

@Service
@Transactional
public class PiloteServiceImpl implements PiloteService {

    private final PiloteRepository piloteRepository;
    private final EcurieRepository ecurieRepository;

    public PiloteServiceImpl(
            PiloteRepository piloteRepository,
            EcurieRepository ecurieRepository
    ) {
        this.piloteRepository = piloteRepository;
        this.ecurieRepository = ecurieRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PiloteResponse> rechercher(String recherche, Long ecurieId, Pays nationalite) {

        String terme = normaliser(recherche);

        return piloteRepository.findAllByOrderByNumeroAsc()
                .stream()
                .filter(pilote -> correspondAuTerme(pilote, terme))
                .filter(pilote -> ecurieId == null
                        || (pilote.getEcurie() != null
                        && Objects.equals(pilote.getEcurie().getId(), ecurieId)))
                .filter(pilote -> nationalite == null || pilote.getNationalite() == nationalite)
                .map(PiloteMapper::versResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PiloteResponse findById(Long id) {
        return PiloteMapper.versResponse(chargerPilote(id));
    }

    @Override
    public PiloteResponse creer(PiloteRequest request) {

        verifierUnicite(request, null);

        Pilote pilote = new Pilote();
        PiloteMapper.appliquer(request, pilote, chargerEcurie(request.ecurieId()));

        return PiloteMapper.versResponse(piloteRepository.save(pilote));
    }

    @Override
    public PiloteResponse modifier(Long id, PiloteRequest request) {

        Pilote pilote = chargerPilote(id);

        verifierUnicite(request, id);

        PiloteMapper.appliquer(request, pilote, chargerEcurie(request.ecurieId()));

        return PiloteMapper.versResponse(piloteRepository.save(pilote));
    }

    @Override
    public void supprimer(Long id) {
        piloteRepository.delete(chargerPilote(id));
    }

    // --- privé -------------------------------------------------------------

    private Pilote chargerPilote(Long id) {
        return piloteRepository.findById(id)
                .orElseThrow(() -> RessourceIntrouvableException.pilote(id));
    }

    private Ecurie chargerEcurie(Long ecurieId) {

        if (ecurieId == null) {
            return null;
        }

        return ecurieRepository.findById(ecurieId)
                .orElseThrow(() -> RessourceIntrouvableException.ecurie(ecurieId));
    }

    /**
     * Deux contraintes d'unicité en base : le numéro de course et le couple nom/prénom.
     * On les contrôle ici pour renvoyer un message clair plutôt qu'une erreur SQL brute.
     * L'identifiant courant est exclu du contrôle lors d'une modification.
     */
    private void verifierUnicite(PiloteRequest request, Long idCourant) {

        piloteRepository.findByNumero(request.numero())
                .filter(existant -> !Objects.equals(existant.getId(), idCourant))
                .ifPresent(existant -> {
                    throw new ConflitException(
                            "Le numéro " + request.numero() + " est déjà porté par "
                                    + existant.getPrenom() + " " + existant.getNom() + "."
                    );
                });

        piloteRepository
                .findByNomIgnoreCaseAndPrenomIgnoreCase(request.nom().trim(), request.prenom().trim())
                .filter(existant -> !Objects.equals(existant.getId(), idCourant))
                .ifPresent(existant -> {
                    throw new ConflitException(
                            "Le pilote " + request.prenom().trim() + " " + request.nom().trim()
                                    + " figure déjà dans la base."
                    );
                });
    }

    private boolean correspondAuTerme(Pilote pilote, String terme) {

        if (terme == null) {
            return true;
        }

        String identite = normaliser(pilote.getPrenom() + " " + pilote.getNom());

        return identite != null && identite.contains(terme);
    }

    /** Minuscules sans accents : « hulkenberg » retrouve « Hülkenberg ». */
    private String normaliser(String valeur) {

        if (valeur == null || valeur.isBlank()) {
            return null;
        }

        return Normalizer
                .normalize(valeur.trim().toLowerCase(Locale.FRENCH), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
    }
}
