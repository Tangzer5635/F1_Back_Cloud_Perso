package net.ent.etnc.formule1.exceptions;

/** Traduite en HTTP 409 : la donnée envoyée entre en conflit avec une donnée existante. */
public class ConflitException extends RuntimeException {

    public ConflitException(String message) {
        super(message);
    }
}
