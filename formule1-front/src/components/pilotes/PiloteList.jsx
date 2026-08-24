import PiloteRow from "./PiloteRow";

export default function PiloteList({ pilotes, peutModifier, onModifier, onSupprimer }) {

    if (pilotes.length === 0) {
        return (
            <div className="etat-vide">
                <strong>Aucun pilote ne correspond</strong>
                Élargissez la recherche ou retirez un filtre.
            </div>
        );
    }

    return (
        <div className="tour">

            <div className="tour-entete" aria-hidden="true">
                <div style={{ textAlign: "right" }}>N°</div>
                <div>Pilote</div>
                <div>Écurie</div>
                <div>Palmarès</div>
                <div>Âge</div>
                <div />
            </div>

            {pilotes.map((pilote) => (
                <PiloteRow
                    key={pilote.id}
                    pilote={pilote}
                    peutModifier={peutModifier}
                    onModifier={onModifier}
                    onSupprimer={onSupprimer}
                />
            ))}

        </div>
    );
}
