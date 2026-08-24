import { useMemo, useState } from "react";

const FORMULAIRE_VIDE = {
    nom: "",
    prenom: "",
    numero: "",
    nationalite: "",
    dateNaissance: "",
    victoires: "0",
    titres: "0",
    ecurieId: "",
};

/** Les champs du formulaire, dans l'ordre, pour réinitialiser les erreurs d'un bloc. */
const CHAMPS = Object.keys(FORMULAIRE_VIDE);

function valeursDepuis(pilote) {

    if (!pilote) {
        return FORMULAIRE_VIDE;
    }

    return {
        nom: pilote.nom,
        prenom: pilote.prenom,
        numero: String(pilote.numero),
        nationalite: pilote.nationalite,
        dateNaissance: pilote.dateNaissance,
        victoires: String(pilote.victoires ?? 0),
        titres: String(pilote.titres ?? 0),
        ecurieId: pilote.ecurie ? String(pilote.ecurie.id) : "",
    };
}

/**
 * Le formulaire ne connaît pas l'API : il remonte des valeurs propres via onSubmit
 * et se contente d'afficher les erreurs de champ que la page lui redonne.
 *
 * L'état part des propriétés au premier rendu. La page monte un formulaire neuf
 * pour chaque pilote (prop `key`), ce qui évite de resynchroniser props et état
 * dans un effet.
 */
export default function PiloteForm({
    pilote,
    ecuries,
    pays,
    erreursServeur,
    enCours,
    onSubmit,
    onAnnuler,
}) {

    const [form, setForm] = useState(() => valeursDepuis(pilote));
    const [erreursLocales, setErreursLocales] = useState({});

    // Les messages du serveur s'affichent tant que l'utilisateur n'a pas retouché le champ.
    const erreurs = { ...(erreursServeur ?? {}), ...erreursLocales };

    const aujourdhui = useMemo(() => new Date().toISOString().slice(0, 10), []);

    const modifier = (evenement) => {

        const { name, value } = evenement.target;

        setForm((precedent) => ({ ...precedent, [name]: value }));
        setErreursLocales((precedent) => ({ ...precedent, [name]: undefined }));
    };

    /** Mêmes règles que Bean Validation côté serveur : l'utilisateur est corrigé sans aller-retour. */
    const valider = () => {

        // Toutes les clés sont présentes : poser le résultat efface aussi
        // les messages que le serveur avait renvoyés pour les champs corrigés.
        const trouvees = Object.fromEntries(CHAMPS.map((champName) => [champName, undefined]));

        if (!form.nom.trim()) trouvees.nom = "Le nom est obligatoire.";
        if (!form.prenom.trim()) trouvees.prenom = "Le prénom est obligatoire.";

        const numero = Number(form.numero);

        if (!form.numero) {
            trouvees.numero = "Le numéro est obligatoire.";
        } else if (!Number.isInteger(numero) || numero < 1 || numero > 99) {
            trouvees.numero = "Le numéro doit être un entier compris entre 1 et 99.";
        }

        if (!form.nationalite) trouvees.nationalite = "La nationalité est obligatoire.";

        if (!form.dateNaissance) {
            trouvees.dateNaissance = "La date de naissance est obligatoire.";
        } else if (form.dateNaissance >= aujourdhui) {
            trouvees.dateNaissance = "La date de naissance doit être dans le passé.";
        }

        if (Number(form.victoires) < 0) trouvees.victoires = "Valeur négative impossible.";
        if (Number(form.titres) < 0) trouvees.titres = "Valeur négative impossible.";

        return trouvees;
    };

    const envoyer = (evenement) => {

        evenement.preventDefault();

        const trouvees = valider();

        setErreursLocales(trouvees);

        if (Object.values(trouvees).some(Boolean)) {
            return;
        }

        onSubmit({
            nom: form.nom.trim(),
            prenom: form.prenom.trim(),
            numero: Number(form.numero),
            nationalite: form.nationalite,
            dateNaissance: form.dateNaissance,
            victoires: Number(form.victoires || 0),
            titres: Number(form.titres || 0),
            ecurieId: form.ecurieId ? Number(form.ecurieId) : null,
        });
    };

    const champ = (nom, label, options = {}) => (
        <div className={options.large ? "pleine-largeur" : undefined}>

            <label className="champ-label" htmlFor={nom}>
                {label}
            </label>

            <input
                id={nom}
                name={nom}
                className={`champ${erreurs[nom] ? " champ-invalide" : ""}`}
                value={form[nom]}
                onChange={modifier}
                aria-invalid={Boolean(erreurs[nom])}
                {...options.input}
            />

            {erreurs[nom] && <span className="champ-erreur">{erreurs[nom]}</span>}

        </div>
    );

    return (
        <form onSubmit={envoyer} noValidate>

            <div className="formulaire-grille">

                {champ("prenom", "Prénom", { input: { placeholder: "Isack", maxLength: 60 } })}
                {champ("nom", "Nom", { input: { placeholder: "Hadjar", maxLength: 60 } })}

                {champ("numero", "Numéro de course", {
                    input: { type: "number", min: 1, max: 99, placeholder: "6" },
                })}

                <div>
                    <label className="champ-label" htmlFor="nationalite">
                        Nationalité
                    </label>

                    <select
                        id="nationalite"
                        name="nationalite"
                        className={`champ${erreurs.nationalite ? " champ-invalide" : ""}`}
                        value={form.nationalite}
                        onChange={modifier}
                    >
                        <option value="">À choisir</option>
                        {pays.map((unPays) => (
                            <option key={unPays.code} value={unPays.code}>
                                {unPays.drapeau} {unPays.libelle}
                            </option>
                        ))}
                    </select>

                    {erreurs.nationalite && (
                        <span className="champ-erreur">{erreurs.nationalite}</span>
                    )}
                </div>

                {champ("dateNaissance", "Date de naissance", {
                    input: { type: "date", max: aujourdhui },
                })}

                <div>
                    <label className="champ-label" htmlFor="ecurieId">
                        Écurie
                    </label>

                    <select
                        id="ecurieId"
                        name="ecurieId"
                        className={`champ${erreurs.ecurieId ? " champ-invalide" : ""}`}
                        value={form.ecurieId}
                        onChange={modifier}
                    >
                        <option value="">Sans baquet</option>
                        {ecuries.map((ecurie) => (
                            <option key={ecurie.id} value={ecurie.id}>
                                {ecurie.nom}
                            </option>
                        ))}
                    </select>

                    {erreurs.ecurieId && <span className="champ-erreur">{erreurs.ecurieId}</span>}
                </div>

                {champ("victoires", "Victoires en carrière", {
                    input: { type: "number", min: 0 },
                })}

                {champ("titres", "Titres mondiaux", {
                    input: { type: "number", min: 0 },
                })}

            </div>

            <div className="formulaire-actions">

                <button type="button" className="btn" onClick={onAnnuler}>
                    Annuler
                </button>

                <button type="submit" className="btn btn-principal" disabled={enCours}>
                    {enCours ? "Enregistrement…" : pilote ? "Enregistrer" : "Ajouter le pilote"}
                </button>

            </div>

        </form>
    );
}
