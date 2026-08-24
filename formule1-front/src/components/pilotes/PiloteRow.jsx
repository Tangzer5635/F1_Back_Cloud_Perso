export default function PiloteRow({ pilote, peutModifier, onModifier, onSupprimer }) {

    const couleur = pilote.ecurie?.couleur ?? "#38414e";

    return (
        <div className="tour-ligne" style={{ "--couleur-ecurie": couleur }}>

            <div className="numero">{pilote.numero}</div>

            <div className="pilote-identite">
                <div className="pilote-nom">
                    {pilote.prenom} <b>{pilote.nom}</b>
                </div>
                <div className="pilote-meta">
                    {pilote.drapeau} {pilote.nationaliteLibelle}
                </div>
            </div>

            <div className="ecurie-etiquette">
                <i className="pastille" style={{ backgroundColor: couleur }} aria-hidden="true" />
                <span>{pilote.ecurie?.nom ?? "Sans baquet"}</span>
            </div>

            <div className="palmares">
                <b>{pilote.victoires}</b> victoire{pilote.victoires > 1 ? "s" : ""}
                {pilote.titres > 0 && (
                    <>
                        {" · "}
                        <em>{pilote.titres} titre{pilote.titres > 1 ? "s" : ""}</em>
                    </>
                )}
            </div>

            <div className="donnee">{pilote.age} ans</div>

            <div className="actions">
                {peutModifier ? (
                    <>
                        <button
                            type="button"
                            className="btn btn-petit"
                            onClick={() => onModifier(pilote)}
                        >
                            Modifier
                        </button>

                        <button
                            type="button"
                            className="btn btn-petit btn-danger"
                            onClick={() => onSupprimer(pilote)}
                        >
                            Supprimer
                        </button>
                    </>
                ) : null}
            </div>

        </div>
    );
}
