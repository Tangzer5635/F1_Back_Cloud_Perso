import { Link } from "react-router-dom";

export default function NotFound() {

    return (
        <main className="page">
            <div className="conteneur introuvable">

                <div className="introuvable-code">404</div>

                <h1 className="page-titre">Hors piste</h1>

                <p className="page-sous-titre" style={{ margin: "10px auto 26px" }}>
                    Cette adresse ne correspond à aucune page de l'application.
                </p>

                <Link to="/" className="btn btn-principal">
                    Revenir à l'accueil
                </Link>

            </div>
        </main>
    );
}
