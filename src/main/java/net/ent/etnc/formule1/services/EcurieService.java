package net.ent.etnc.formule1.services;

import net.ent.etnc.formule1.dto.EcurieRequest;
import net.ent.etnc.formule1.dto.EcurieResponse;
import net.ent.etnc.formule1.dto.PiloteResponse;

import java.util.List;

public interface EcurieService {

    List<EcurieResponse> findAll();

    EcurieResponse findById(Long id);

    List<PiloteResponse> findPilotes(Long id);

    EcurieResponse creer(EcurieRequest request);

    EcurieResponse modifier(Long id, EcurieRequest request);

    void supprimer(Long id);
}
