package net.ent.etnc.formule1.services;

import net.ent.etnc.formule1.dto.PiloteRequest;
import net.ent.etnc.formule1.dto.PiloteResponse;
import net.ent.etnc.formule1.models.enumeration.Pays;

import java.util.List;

public interface PiloteService {

    List<PiloteResponse> rechercher(String recherche, Long ecurieId, Pays nationalite);

    PiloteResponse findById(Long id);

    PiloteResponse creer(PiloteRequest request);

    PiloteResponse modifier(Long id, PiloteRequest request);

    void supprimer(Long id);
}
