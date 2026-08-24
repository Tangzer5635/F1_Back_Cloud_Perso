package net.ent.etnc.formule1.exceptions;

/** Traduite en HTTP 404 par le GlobalExceptionHandler. */
public class RessourceIntrouvableException extends RuntimeException {

    public RessourceIntrouvableException(String message) {
        super(message);
    }

    public static RessourceIntrouvableException pilote(Long id) {
        return new RessourceIntrouvableException("Aucun pilote ne porte l'identifiant " + id + ".");
    }

    public static RessourceIntrouvableException ecurie(Long id) {
        return new RessourceIntrouvableException("Aucune écurie ne porte l'identifiant " + id + ".");
    }
}
