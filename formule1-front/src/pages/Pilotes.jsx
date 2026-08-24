import { useCallback, useEffect, useState } from "react";

import PiloteFiltres from "../components/pilotes/PiloteFiltres";
import PiloteForm from "../components/pilotes/PiloteForm";
import PiloteList from "../components/pilotes/PiloteList";
import Message from "../components/ui/Message";
import Modale from "../components/ui/Modale";
import { useAuth } from "../hooks/useAuth";
import { getEcuries } from "../services/ecurieService";
import {
    createPilote,
    deletePilote,
    getPilotes,
    updatePilote,
} from "../services/piloteService";
import { getPays } from "../services/referentielService";

const FILTRES_VIDES = { recherche: "", ecurieId: "", nationalite: "" };

export default function Pilotes() {

    const { estAdmin } = useAuth();

    const [pilotes, setPilotes] = useState([]);
    const [ecuries, setEcuries] = useState([]);
    const [pays, setPays] = useState([]);

    const [filtres, setFiltres] = useState(FILTRES_VIDES);
    const [chargement, setChargement] = useState(true);
    const [erreur, setErreur] = useState(null);
    const [succes, setSucces] = useState(null);

    const [modaleOuverte, setModaleOuverte] = useState(false);
    const [piloteEnEdition, setPiloteEnEdition] = useState(null);
    const [erreursFormulaire, setErreursFormulaire] = useState(null);
    const [envoiEnCours, setEnvoiEnCours] = useState(false);

    // Les référentiels ne changent pas pendant la session : chargés une seule fois.
    useEffect(() => {
        Promise.all([getEcuries(), getPays()])
            .then(([listeEcuries, listePays]) => {
                setEcuries(listeEcuries);
                setPays(listePays);
            })
            .catch((exception) => setErreur(exception.message));
    }, []);

    const chargerPilotes = useCallback(async (filtresCourants) => {
        try {
            setChargement(true);
            setErreur(null);
            setPilotes(await getPilotes(filtresCourants));
        } catch (exception) {
            setErreur(exception.message);
        } finally {
            setChargement(false);
        }
    }, []);

    // La recherche est temporisée pour ne pas lancer une requête par frappe.
    useEffect(() => {
        const minuterie = setTimeout(() => chargerPilotes(filtres), 250);
        return () => clearTimeout(minuterie);
    }, [filtres, chargerPilotes]);

    const ouvrirCreation = () => {
        setPiloteEnEdition(null);
        setErreursFormulaire(null);
        setModaleOuverte(true);
    };

    const ouvrirEdition = (pilote) => {
        setPiloteEnEdition(pilote);
        setErreursFormulaire(null);
        setModaleOuverte(true);
    };

    const fermerModale = () => {
        setModaleOuverte(false);
        setPiloteEnEdition(null);
        setErreursFormulaire(null);
    };

    const enregistrer = async (donnees) => {

        try {
            setEnvoiEnCours(true);
            setErreur(null);
            setErreursFormulaire(null);

            if (piloteEnEdition) {
                await updatePilote(piloteEnEdition.id, donnees);
                setSucces(`${donnees.prenom} ${donnees.nom} a été mis à jour.`);
            } else {
                await createPilote(donnees);
                setSucces(`${donnees.prenom} ${donnees.nom} a rejoint la grille.`);
            }

            fermerModale();
            await chargerPilotes(filtres);

        } catch (exception) {

            // 400 : l'API détaille les champs fautifs, ils retournent dans le formulaire.
            if (exception.champs) {
                setErreursFormulaire(exception.champs);
            } else {
                setErreur(exception.message);
            }

        } finally {
            setEnvoiEnCours(false);
        }
    };

    const supprimer = async (pilote) => {

        const confirme = window.confirm(
            `Retirer ${pilote.prenom} ${pilote.nom} de la grille ? Cette action est définitive.`
        );

        if (!confirme) {
            return;
        }

        try {
            setErreur(null);
            await deletePilote(pilote.id);
            setSucces(`${pilote.prenom} ${pilote.nom} a été retiré de la grille.`);
            await chargerPilotes(filtres);
        } catch (exception) {
            setErreur(exception.message);
        }
    };

    return (
        <main className="page">
            <div className="conteneur">

                <div className="page-entete">

                    <div>
                        <div className="eyebrow">Championnat du monde 2026</div>
                        <h1 className="page-titre">Pilotes</h1>
                        <p className="page-sous-titre">
                            {pilotes.length} pilote{pilotes.length > 1 ? "s" : ""} affiché
                            {pilotes.length > 1 ? "s" : ""}, triés par numéro de course.
                            {!estAdmin && " Votre compte est en lecture seule."}
                        </p>
                    </div>

                    {estAdmin && (
                        <button type="button" className="btn btn-principal" onClick={ouvrirCreation}>
                            Ajouter un pilote
                        </button>
                    )}

                </div>

                <Message type="erreur">{erreur}</Message>
                <Message type="succes">{succes}</Message>

                <PiloteFiltres
                    filtres={filtres}
                    ecuries={ecuries}
                    pays={pays}
                    onChange={setFiltres}
                    onReinitialiser={() => setFiltres(FILTRES_VIDES)}
                />

                {chargement ? (
                    <div className="chargement">Chargement de la grille…</div>
                ) : (
                    <PiloteList
                        pilotes={pilotes}
                        peutModifier={estAdmin}
                        onModifier={ouvrirEdition}
                        onSupprimer={supprimer}
                    />
                )}

            </div>

            {modaleOuverte && (
                <Modale
                    titre={piloteEnEdition ? "Modifier le pilote" : "Ajouter un pilote"}
                    onFermer={fermerModale}
                >
                    <PiloteForm
                        key={piloteEnEdition?.id ?? "nouveau"}
                        pilote={piloteEnEdition}
                        ecuries={ecuries}
                        pays={pays}
                        erreursServeur={erreursFormulaire}
                        enCours={envoiEnCours}
                        onSubmit={enregistrer}
                        onAnnuler={fermerModale}
                    />
                </Modale>
            )}
        </main>
    );
}
