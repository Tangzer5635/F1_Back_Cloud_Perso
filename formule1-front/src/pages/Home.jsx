import { useEffect, useState } from "react";
import { Link } from "react-router-dom";

import Message from "../components/ui/Message";
import { getStats } from "../services/referentielService";

export default function Home() {

    const [stats, setStats] = useState(null);
    const [erreur, setErreur] = useState(null);

    useEffect(() => {
        getStats()
            .then(setStats)
            .catch((exception) => setErreur(exception.message));
    }, []);

    const total = stats?.repartitionParEcurie?.reduce((somme, part) => somme + part.total, 0) ?? 0;

    return (
        <main>

            <section className="hero">
                <div className="conteneur">

                    <div className="eyebrow">Championnat du monde de Formule 1</div>

                    <h1 className="hero-titre">
                        Saison<br />
                        <em>2026</em>
                    </h1>

                    <p className="hero-texte">
                        Nouvelle réglementation, deux écuries de plus et une grille à
                        22 pilotes. Consultez les engagés, filtrez-les par écurie ou par
                        nationalité, et tenez la liste à jour.
                    </p>

                    <div className="hero-actions">
                        <Link to="/pilotes" className="btn btn-principal">
                            Voir la grille
                        </Link>
                        <Link to="/ecuries" className="btn">
                            Les 11 écuries
                        </Link>
                    </div>

                </div>
            </section>

            <section className="conteneur" style={{ paddingLeft: 0, paddingRight: 0 }}>
                <div className="conteneur">
                    <Message type="erreur">{erreur}</Message>
                </div>
            </section>

            {stats && (
                <>
                    <div className="conteneur">
                        <div className="chiffres">
                            <div className="chiffre">
                                <span className="chiffre-valeur">{stats.nombrePilotes}</span>
                                <span className="chiffre-libelle">Pilotes engagés</span>
                            </div>
                            <div className="chiffre">
                                <span className="chiffre-valeur">{stats.nombreEcuries}</span>
                                <span className="chiffre-libelle">Écuries</span>
                            </div>
                            <div className="chiffre">
                                <span className="chiffre-valeur">{stats.nombreNationalites}</span>
                                <span className="chiffre-libelle">Nationalités</span>
                            </div>
                            <div className="chiffre">
                                <span className="chiffre-valeur">{stats.ageMoyen}</span>
                                <span className="chiffre-libelle">Âge moyen</span>
                            </div>
                        </div>
                    </div>

                    <div className="conteneur">

                        <section className="section">
                            <h2 className="section-titre">Les extrêmes de la grille</h2>

                            <div className="duo">
                                <FicheExtreme
                                    role="Le plus jeune"
                                    pilote={stats.plusJeune}
                                />
                                <FicheExtreme
                                    role="Le plus expérimenté"
                                    pilote={stats.plusExperimente}
                                />
                            </div>
                        </section>

                        <section className="section">
                            <h2 className="section-titre">Répartition des baquets</h2>

                            <div className="repartition">
                                {stats.repartitionParEcurie.map((part) => (
                                    <div
                                        key={part.libelle}
                                        className="repartition-part"
                                        style={{
                                            backgroundColor: part.couleur,
                                            flexGrow: part.total || 0.2,
                                        }}
                                        title={`${part.libelle} : ${part.total}`}
                                    />
                                ))}
                            </div>

                            <div className="repartition-legende">
                                {stats.repartitionParEcurie.map((part) => (
                                    <span key={part.libelle}>
                                        <i
                                            className="pastille"
                                            style={{ backgroundColor: part.couleur }}
                                            aria-hidden="true"
                                        />
                                        {part.libelle} · {part.total}
                                    </span>
                                ))}
                            </div>

                            <p className="page-sous-titre" style={{ marginTop: 16 }}>
                                {total} baquet{total > 1 ? "s" : ""} attribué{total > 1 ? "s" : ""} sur
                                l'ensemble des écuries.
                            </p>
                        </section>

                    </div>
                </>
            )}

        </main>
    );
}

function FicheExtreme({ role, pilote }) {

    if (!pilote) {
        return (
            <article className="fiche">
                <div className="fiche-role">{role}</div>
                <p className="fiche-detail">Aucun pilote enregistré.</p>
            </article>
        );
    }

    return (
        <article
            className="fiche"
            style={{ borderLeft: `3px solid ${pilote.ecurie?.couleur ?? "#38414e"}` }}
        >
            <div className="fiche-role">{role}</div>

            <div className="fiche-nom">
                {pilote.prenom} {pilote.nom}
            </div>

            <p className="fiche-detail">
                {pilote.drapeau} {pilote.nationaliteLibelle} · {pilote.age} ans ·{" "}
                {pilote.ecurie?.nom ?? "sans baquet"} · n° {pilote.numero}
            </p>
        </article>
    );
}
