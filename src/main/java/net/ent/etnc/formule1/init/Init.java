package net.ent.etnc.formule1.init;

import net.ent.etnc.formule1.models.Ecurie;
import net.ent.etnc.formule1.models.Pilote;
import net.ent.etnc.formule1.models.Utilisateur;
import net.ent.etnc.formule1.models.enumeration.Pays;
import net.ent.etnc.formule1.models.enumeration.Role;
import net.ent.etnc.formule1.repositories.EcurieRepository;
import net.ent.etnc.formule1.repositories.PiloteRepository;
import net.ent.etnc.formule1.repositories.UtilisateurRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Jeu de données de départ : la grille du championnat du monde 2026,
 * soit 11 écuries et 22 pilotes.
 *
 * <p>Les victoires et les titres correspondent au palmarès de chaque pilote
 * <strong>à l'ouverture de la saison 2026</strong> (donc arrêté fin 2025). Ce sont
 * des données de départ figées, pas un classement mis à jour course après course.</p>
 *
 * <p>Rien n'est écrit si la base contient déjà des données : relancer
 * l'application ne duplique pas la grille.</p>
 */
@Component
public class Init implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(Init.class);

    private final EcurieRepository ecurieRepository;
    private final PiloteRepository piloteRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    private final String motDePasseAdmin;
    private final String motDePasseUser;

    public Init(
            EcurieRepository ecurieRepository,
            PiloteRepository piloteRepository,
            UtilisateurRepository utilisateurRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.init.mot-de-passe-admin}") String motDePasseAdmin,
            @Value("${app.init.mot-de-passe-user}") String motDePasseUser
    ) {
        this.ecurieRepository = ecurieRepository;
        this.piloteRepository = piloteRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
        this.motDePasseAdmin = motDePasseAdmin;
        this.motDePasseUser = motDePasseUser;
    }

    @Override
    @Transactional
    public void run(String... args) {
        initialiserComptes();
        initialiserGrille();
    }

    private void initialiserComptes() {

        if (utilisateurRepository.count() > 0) {
            return;
        }

        utilisateurRepository.save(creerUtilisateur("admin", motDePasseAdmin, Role.ADMIN));
        utilisateurRepository.save(creerUtilisateur("user", motDePasseUser, Role.USER));

        log.info("Comptes créés : admin (lecture + écriture) et user (lecture seule).");
    }

    private void initialiserGrille() {

        if (ecurieRepository.count() > 0 || piloteRepository.count() > 0) {
            return;
        }

        Map<String, Ecurie> ecuries = new LinkedHashMap<>();

        ecuries.put("McLaren", ecurie(
                "McLaren", "McLaren Formula 1 Team", "Mercedes",
                Pays.ROYAUME_UNI, "#FF8000", 1966, 10));

        ecuries.put("Ferrari", ecurie(
                "Ferrari", "Scuderia Ferrari HP", "Ferrari",
                Pays.ITALIE, "#E8002D", 1950, 16));

        ecuries.put("Mercedes", ecurie(
                "Mercedes", "Mercedes-AMG Petronas Formula One Team", "Mercedes",
                Pays.ALLEMAGNE, "#00D7B6", 2010, 8));

        ecuries.put("Red Bull", ecurie(
                "Red Bull", "Oracle Red Bull Racing", "Red Bull Ford",
                Pays.AUTRICHE, "#3671C6", 2005, 6));

        ecuries.put("Williams", ecurie(
                "Williams", "Atlassian Williams Racing", "Mercedes",
                Pays.ROYAUME_UNI, "#1868DB", 1977, 9));

        ecuries.put("Aston Martin", ecurie(
                "Aston Martin", "Aston Martin Aramco Formula One Team", "Honda",
                Pays.ROYAUME_UNI, "#229971", 2021, 0));

        ecuries.put("Alpine", ecurie(
                "Alpine", "BWT Alpine Formula One Team", "Mercedes",
                Pays.FRANCE, "#00A1E8", 2021, 0));

        ecuries.put("Haas", ecurie(
                "Haas", "TGR Haas F1 Team", "Ferrari",
                Pays.ETATS_UNIS, "#B6BABD", 2016, 0));

        ecuries.put("Racing Bulls", ecurie(
                "Racing Bulls", "Visa Cash App Racing Bulls", "Red Bull Ford",
                Pays.ITALIE, "#6692FF", 2006, 0));

        ecuries.put("Audi", ecurie(
                "Audi", "Audi F1 Team", "Audi",
                Pays.ALLEMAGNE, "#BB0A30", 2026, 0));

        ecuries.put("Cadillac", ecurie(
                "Cadillac", "Cadillac Formula 1 Team", "Ferrari",
                Pays.ETATS_UNIS, "#C9A227", 2026, 0));

        ecurieRepository.saveAll(ecuries.values());

        // McLaren
        pilote(ecuries, "McLaren", 1, "Norris", "Lando", Pays.ROYAUME_UNI, 1999, 11, 13, 11, 1);
        pilote(ecuries, "McLaren", 81, "Piastri", "Oscar", Pays.AUSTRALIE, 2001, 4, 6, 9, 0);

        // Ferrari
        pilote(ecuries, "Ferrari", 16, "Leclerc", "Charles", Pays.MONACO, 1997, 10, 16, 8, 0);
        pilote(ecuries, "Ferrari", 44, "Hamilton", "Lewis", Pays.ROYAUME_UNI, 1985, 1, 7, 105, 7);

        // Mercedes
        pilote(ecuries, "Mercedes", 63, "Russell", "George", Pays.ROYAUME_UNI, 1998, 2, 15, 5, 0);
        pilote(ecuries, "Mercedes", 12, "Antonelli", "Andrea Kimi", Pays.ITALIE, 2006, 8, 25, 0, 0);

        // Red Bull
        pilote(ecuries, "Red Bull", 3, "Verstappen", "Max", Pays.PAYS_BAS, 1997, 9, 30, 71, 4);
        pilote(ecuries, "Red Bull", 6, "Hadjar", "Isack", Pays.FRANCE, 2004, 9, 28, 0, 0);

        // Williams
        pilote(ecuries, "Williams", 23, "Albon", "Alexander", Pays.THAILANDE, 1996, 3, 23, 0, 0);
        pilote(ecuries, "Williams", 55, "Sainz", "Carlos", Pays.ESPAGNE, 1994, 9, 1, 4, 0);

        // Aston Martin
        pilote(ecuries, "Aston Martin", 14, "Alonso", "Fernando", Pays.ESPAGNE, 1981, 7, 29, 32, 2);
        pilote(ecuries, "Aston Martin", 18, "Stroll", "Lance", Pays.CANADA, 1998, 10, 29, 0, 0);

        // Alpine
        pilote(ecuries, "Alpine", 10, "Gasly", "Pierre", Pays.FRANCE, 1996, 2, 7, 1, 0);
        pilote(ecuries, "Alpine", 43, "Colapinto", "Franco", Pays.ARGENTINE, 2003, 5, 27, 0, 0);

        // Haas
        pilote(ecuries, "Haas", 31, "Ocon", "Esteban", Pays.FRANCE, 1996, 9, 17, 1, 0);
        pilote(ecuries, "Haas", 87, "Bearman", "Oliver", Pays.ROYAUME_UNI, 2005, 5, 8, 0, 0);

        // Racing Bulls
        pilote(ecuries, "Racing Bulls", 30, "Lawson", "Liam", Pays.NOUVELLE_ZELANDE, 2002, 2, 11, 0, 0);
        pilote(ecuries, "Racing Bulls", 41, "Lindblad", "Arvid", Pays.ROYAUME_UNI, 2007, 8, 8, 0, 0);

        // Audi
        pilote(ecuries, "Audi", 27, "Hülkenberg", "Nico", Pays.ALLEMAGNE, 1987, 8, 19, 0, 0);
        pilote(ecuries, "Audi", 5, "Bortoleto", "Gabriel", Pays.BRESIL, 2004, 10, 14, 0, 0);

        // Cadillac
        pilote(ecuries, "Cadillac", 11, "Pérez", "Sergio", Pays.MEXIQUE, 1990, 1, 26, 6, 0);
        pilote(ecuries, "Cadillac", 77, "Bottas", "Valtteri", Pays.FINLANDE, 1989, 8, 28, 10, 0);

        log.info(
                "Grille 2026 chargée : {} écuries, {} pilotes.",
                ecurieRepository.count(),
                piloteRepository.count()
        );
    }

    // --- fabriques ---------------------------------------------------------

    private Ecurie ecurie(
            String nom,
            String nomComplet,
            String motoriste,
            Pays pays,
            String couleur,
            int anneeArrivee,
            int titresConstructeurs
    ) {
        Ecurie ecurie = new Ecurie();

        ecurie.setNom(nom);
        ecurie.setNomComplet(nomComplet);
        ecurie.setMotoriste(motoriste);
        ecurie.setPays(pays);
        ecurie.setCouleur(couleur);
        ecurie.setAnneeArrivee(anneeArrivee);
        ecurie.setTitresConstructeurs(titresConstructeurs);

        return ecurie;
    }

    private void pilote(
            Map<String, Ecurie> ecuries,
            String nomEcurie,
            int numero,
            String nom,
            String prenom,
            Pays nationalite,
            int annee,
            int mois,
            int jour,
            int victoires,
            int titres
    ) {
        Pilote pilote = new Pilote();

        pilote.setNumero(numero);
        pilote.setNom(nom);
        pilote.setPrenom(prenom);
        pilote.setNationalite(nationalite);
        pilote.setDateNaissance(LocalDate.of(annee, mois, jour));
        pilote.setVictoires(victoires);
        pilote.setTitres(titres);
        pilote.setEcurie(ecuries.get(nomEcurie));

        piloteRepository.save(pilote);
    }

    private Utilisateur creerUtilisateur(String username, String motDePasse, Role role) {

        Utilisateur utilisateur = new Utilisateur();

        utilisateur.setUsername(username);
        utilisateur.setPassword(passwordEncoder.encode(motDePasse));
        utilisateur.setRole(role);

        return utilisateur;
    }
}
