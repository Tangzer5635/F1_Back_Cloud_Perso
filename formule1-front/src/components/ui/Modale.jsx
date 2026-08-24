import { useEffect, useRef } from "react";

/** Fenêtre modale : fermeture par Échap, par clic sur le voile ou par la croix. */
export default function Modale({ titre, onFermer, children }) {

    const contenuRef = useRef(null);

    useEffect(() => {

        const surTouche = (evenement) => {
            if (evenement.key === "Escape") {
                onFermer();
            }
        };

        document.addEventListener("keydown", surTouche);
        document.body.style.overflow = "hidden";

        contenuRef.current?.focus();

        return () => {
            document.removeEventListener("keydown", surTouche);
            document.body.style.overflow = "";
        };
    }, [onFermer]);

    return (
        <div
            className="voile"
            onMouseDown={(evenement) => {
                if (evenement.target === evenement.currentTarget) {
                    onFermer();
                }
            }}
        >
            <div
                className="modale"
                role="dialog"
                aria-modal="true"
                aria-label={titre}
                tabIndex={-1}
                ref={contenuRef}
            >
                <header className="modale-entete">

                    <h2 className="modale-titre">{titre}</h2>

                    <button
                        type="button"
                        className="modale-fermer"
                        onClick={onFermer}
                        aria-label="Fermer"
                    >
                        ×
                    </button>

                </header>

                <div className="modale-corps">
                    {children}
                </div>
            </div>
        </div>
    );
}
