package net.ent.etnc.formule1.mappers;

import net.ent.etnc.formule1.dto.PiloteRequest;
import net.ent.etnc.formule1.dto.PiloteResponse;
import net.ent.etnc.formule1.models.Ecurie;
import net.ent.etnc.formule1.models.Pilote;

public final class PiloteMapper {

    private PiloteMapper() {
    }

    public static PiloteResponse versResponse(Pilote pilote) {

        return new PiloteResponse(
                pilote.getId(),
                pilote.getNom(),
                pilote.getPrenom(),
                pilote.getNumero(),
                pilote.getNationalite().name(),
                pilote.getNationalite().getLibelle(),
                pilote.getNationalite().getDrapeau(),
                pilote.getDateNaissance(),
                pilote.getAge(),
                pilote.getVictoires(),
                pilote.getTitres(),
                EcurieMapper.versResume(pilote.getEcurie())
        );
    }

    /**
     * L'écurie est résolue par le service (elle demande un accès en base),
     * elle est donc passée en paramètre plutôt que devinée ici.
     */
    public static void appliquer(PiloteRequest request, Pilote cible, Ecurie ecurie) {

        cible.setNom(request.nom().trim());
        cible.setPrenom(request.prenom().trim());
        cible.setNumero(request.numero());
        cible.setNationalite(request.nationalite());
        cible.setDateNaissance(request.dateNaissance());
        cible.setVictoires(request.victoires() == null ? 0 : request.victoires());
        cible.setTitres(request.titres() == null ? 0 : request.titres());
        cible.setEcurie(ecurie);
    }
}
