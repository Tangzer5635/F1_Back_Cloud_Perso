import { useEffect, useState } from "react";

import Message from "../components/ui/Message";
import { getEcuries } from "../services/ecurieService";
import { getPilotes } from "../services/piloteService";

export default function Ecuries() {

    const [ecuries, setEcuries] = useState([]);
    const [pilotes, setPilotes] = useState([]);
    const [chargement, setChargement] = useState(true);
    const [erreur, setErreur] = useState(null);

    useEffect(() => {
        Promise.all([getEcuries(), getPilotes()])
            .then(([listeEcuries, listePilotes]) => {
                setEcuries(listeEcuries);
                setPilotes(listePilotes);
            })
            .catch((exception) => setErreur(exception.message))
            .finally(() => setChargement(false));
    }, []);

    // Un seul appel pour tous les pilotes, puis regroupement local :
    // évite une requête par écurie.
    const pilotesParEcurie = pilotes.reduce((groupes, pilote) => {

        const cle = pilote.ecurie?.id ?? "sans";

        return { ...groupes, [cle]: [...(groupes[cle] ?? []), pilote] };
    }, {});

    return (
        <main className="page">
            <div className="conteneur">

                <div className="page-entete">
                    <div>
                        <div className="eyebrow">Constructeurs engagés</div>
                        <h1 className="page-titre">Écuries</h1>
                        <p className="page-sous-titre">
                            Audi reprend Sauber et Cadillac fait son entrée : la grille
                            2026 compte onze constructeurs.
                        </p>
                    </div>
                </div>

                <Message type="erreur">{erreur}</Message>

                {chargement ? (
                    <div className="chargement">Chargement des écuries…</div>
                ) : (
                    <div className="grille-ecuries">
                        {ecuries.map((ecurie) => (
                            <CarteEcurie
                                key={ecurie.id}
                                ecurie={ecurie}
                                pilotes={pilotesParEcurie[ecurie.id] ?? []}
                            />
                        ))}
                    </div>
                )}

            </div>
        </main>
    );
}

function CarteEcurie({ ecurie, pilotes }) {

    return (
        <article className="carte-ecurie" style={{ "--couleur-ecurie": ecurie.couleur }}>

            <h2 className="carte-ecurie-nom">{ecurie.nom}</h2>
            <p className="carte-ecurie-complet">{ecurie.nomComplet}</p>

            <dl className="carte-ecurie-lignes">
                <div className="ligne-donnee">
                    <dt>Motoriste</dt>
                    <dd>{ecurie.motoriste}</dd>
                </div>
                <div className="ligne-donnee">
                    <dt>Nationalité</dt>
                    <dd>{ecurie.drapeau} {ecurie.paysLibelle}</dd>
                </div>
                <div className="ligne-donnee">
                    <dt>En F1 depuis</dt>
                    <dd>{ecurie.anneeArrivee}</dd>
                </div>
                <div className="ligne-donnee">
                    <dt>Titres constructeurs</dt>
                    <dd>{ecurie.titresConstructeurs}</dd>
                </div>
            </dl>

            <div className="carte-ecurie-pilotes">
                {pilotes.length === 0 ? (
                    <span className="fiche-detail">Aucun pilote rattaché.</span>
                ) : (
                    pilotes.map((pilote) => (
                        <span key={pilote.id} className="jeton-pilote">
                            <b>{pilote.numero}</b> {pilote.prenom} {pilote.nom}
                        </span>
                    ))
                )}
            </div>

        </article>
    );
}
