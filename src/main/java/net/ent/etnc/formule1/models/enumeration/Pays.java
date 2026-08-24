package net.ent.etnc.formule1.models.enumeration;

/**
 * Nationalités présentes sur la grille F1 2026.
 * Chaque valeur porte son libellé français et son drapeau,
 * ce qui évite de dupliquer ces informations côté React.
 */
public enum Pays {

    ALLEMAGNE("Allemagne", "\uD83C\uDDE9\uD83C\uDDEA"),
    ARGENTINE("Argentine", "\uD83C\uDDE6\uD83C\uDDF7"),
    AUSTRALIE("Australie", "\uD83C\uDDE6\uD83C\uDDFA"),
    AUTRICHE("Autriche", "\uD83C\uDDE6\uD83C\uDDF9"),
    BELGIQUE("Belgique", "\uD83C\uDDE7\uD83C\uDDEA"),
    BRESIL("Brésil", "\uD83C\uDDE7\uD83C\uDDF7"),
    CANADA("Canada", "\uD83C\uDDE8\uD83C\uDDE6"),
    ESPAGNE("Espagne", "\uD83C\uDDEA\uD83C\uDDF8"),
    ETATS_UNIS("États-Unis", "\uD83C\uDDFA\uD83C\uDDF8"),
    FINLANDE("Finlande", "\uD83C\uDDEB\uD83C\uDDEE"),
    FRANCE("France", "\uD83C\uDDEB\uD83C\uDDF7"),
    ITALIE("Italie", "\uD83C\uDDEE\uD83C\uDDF9"),
    JAPON("Japon", "\uD83C\uDDEF\uD83C\uDDF5"),
    MEXIQUE("Mexique", "\uD83C\uDDF2\uD83C\uDDFD"),
    MONACO("Monaco", "\uD83C\uDDF2\uD83C\uDDE8"),
    NOUVELLE_ZELANDE("Nouvelle-Zélande", "\uD83C\uDDF3\uD83C\uDDFF"),
    PAYS_BAS("Pays-Bas", "\uD83C\uDDF3\uD83C\uDDF1"),
    ROYAUME_UNI("Royaume-Uni", "\uD83C\uDDEC\uD83C\uDDE7"),
    SUISSE("Suisse", "\uD83C\uDDE8\uD83C\uDDED"),
    THAILANDE("Thaïlande", "\uD83C\uDDF9\uD83C\uDDED");

    private final String libelle;
    private final String drapeau;

    Pays(String libelle, String drapeau) {
        this.libelle = libelle;
        this.drapeau = drapeau;
    }

    public String getLibelle() {
        return libelle;
    }

    public String getDrapeau() {
        return drapeau;
    }
}
