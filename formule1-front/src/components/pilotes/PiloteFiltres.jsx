export default function PiloteFiltres({ filtres, ecuries, pays, onChange, onReinitialiser }) {

    const modifier = (champ) => (evenement) =>
        onChange({ ...filtres, [champ]: evenement.target.value });

    const actifs = Boolean(filtres.recherche || filtres.ecurieId || filtres.nationalite);

    return (
        <div className="filtres">

            <div>
                <label className="champ-label" htmlFor="recherche">
                    Rechercher
                </label>
                <input
                    id="recherche"
                    className="champ"
                    type="search"
                    placeholder="Nom ou prénom"
                    value={filtres.recherche}
                    onChange={modifier("recherche")}
                />
            </div>

            <div>
                <label className="champ-label" htmlFor="filtre-ecurie">
                    Écurie
                </label>
                <select
                    id="filtre-ecurie"
                    className="champ"
                    value={filtres.ecurieId}
                    onChange={modifier("ecurieId")}
                >
                    <option value="">Toutes</option>
                    {ecuries.map((ecurie) => (
                        <option key={ecurie.id} value={ecurie.id}>
                            {ecurie.nom}
                        </option>
                    ))}
                </select>
            </div>

            <div>
                <label className="champ-label" htmlFor="filtre-nationalite">
                    Nationalité
                </label>
                <select
                    id="filtre-nationalite"
                    className="champ"
                    value={filtres.nationalite}
                    onChange={modifier("nationalite")}
                >
                    <option value="">Toutes</option>
                    {pays.map((unPays) => (
                        <option key={unPays.code} value={unPays.code}>
                            {unPays.drapeau} {unPays.libelle}
                        </option>
                    ))}
                </select>
            </div>

            <div className="filtres-fin">
                <button
                    type="button"
                    className="btn"
                    onClick={onReinitialiser}
                    disabled={!actifs}
                >
                    Effacer
                </button>
            </div>

        </div>
    );
}
