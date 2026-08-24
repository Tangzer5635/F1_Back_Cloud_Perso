package net.ent.etnc.formule1.mappers;

import net.ent.etnc.formule1.dto.EcurieRequest;
import net.ent.etnc.formule1.dto.EcurieResponse;
import net.ent.etnc.formule1.dto.EcurieResumeResponse;
import net.ent.etnc.formule1.models.Ecurie;

public final class EcurieMapper {

    private EcurieMapper() {
    }

    public static EcurieResponse versResponse(Ecurie ecurie) {

        return new EcurieResponse(
                ecurie.getId(),
                ecurie.getNom(),
                ecurie.getNomComplet(),
                ecurie.getMotoriste(),
                ecurie.getPays().name(),
                ecurie.getPays().getLibelle(),
                ecurie.getPays().getDrapeau(),
                ecurie.getCouleur(),
                ecurie.getAnneeArrivee(),
                ecurie.getTitresConstructeurs(),
                ecurie.getPilotes() == null ? 0 : ecurie.getPilotes().size()
        );
    }

    public static EcurieResumeResponse versResume(Ecurie ecurie) {

        if (ecurie == null) {
            return null;
        }

        return new EcurieResumeResponse(
                ecurie.getId(),
                ecurie.getNom(),
                ecurie.getCouleur()
        );
    }

    /** Applique les champs de la requête sur une entité neuve ou existante. */
    public static void appliquer(EcurieRequest request, Ecurie cible) {

        cible.setNom(request.nom().trim());
        cible.setNomComplet(request.nomComplet().trim());
        cible.setMotoriste(request.motoriste().trim());
        cible.setPays(request.pays());
        cible.setCouleur(request.couleur().toUpperCase());
        cible.setAnneeArrivee(request.anneeArrivee());
        cible.setTitresConstructeurs(request.titresConstructeurs());
    }
}
