import { useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";

import Message from "../components/ui/Message";
import { useAuth } from "../hooks/useAuth";

export default function Login() {

    const navigate = useNavigate();
    const location = useLocation();

    // Le hook est appelé au niveau du composant. En v1 il était appelé dans le
    // gestionnaire de soumission, ce qui faisait planter React à chaque connexion.
    const { login } = useAuth();

    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [erreur, setErreur] = useState(null);
    const [enCours, setEnCours] = useState(false);

    const destination = location.state?.depuis ?? "/pilotes";

    const envoyer = async (evenement) => {

        evenement.preventDefault();

        try {
            setEnCours(true);
            setErreur(null);

            await login(username.trim(), password);

            navigate(destination, { replace: true });

        } catch (exception) {
            setErreur(exception.message);
        } finally {
            setEnCours(false);
        }
    };

    return (
        <main className="connexion">
            <section className="connexion-carte">

                <div className="eyebrow">Accès à la gestion</div>
                <h1 className="connexion-titre">Connexion</h1>
                <p className="connexion-texte">
                    La consultation est libre. Un compte est nécessaire pour ouvrir la
                    grille, et le rôle ADMIN pour la modifier.
                </p>

                <form onSubmit={envoyer} noValidate>

                    <div className="connexion-champs">

                        <div>
                            <label className="champ-label" htmlFor="username">
                                Nom d'utilisateur
                            </label>
                            <input
                                id="username"
                                className="champ"
                                type="text"
                                value={username}
                                onChange={(evenement) => setUsername(evenement.target.value)}
                                placeholder="admin"
                                autoComplete="username"
                                required
                            />
                        </div>

                        <div>
                            <label className="champ-label" htmlFor="password">
                                Mot de passe
                            </label>
                            <input
                                id="password"
                                className="champ"
                                type="password"
                                value={password}
                                onChange={(evenement) => setPassword(evenement.target.value)}
                                placeholder="••••••••"
                                autoComplete="current-password"
                                required
                            />
                        </div>

                    </div>

                    <div style={{ marginTop: 18 }}>
                        <Message type="erreur">{erreur}</Message>
                    </div>

                    <button
                        type="submit"
                        className="btn btn-principal"
                        style={{ marginTop: 6, width: "100%", justifyContent: "center" }}
                        disabled={enCours || !username || !password}
                    >
                        {enCours ? "Connexion…" : "Se connecter"}
                    </button>

                </form>

                <div className="connexion-aide">
                    Comptes de démonstration<br />
                    <b>admin</b> / admin123 — lecture et écriture<br />
                    <b>user</b> / user123 — lecture seule
                </div>

            </section>
        </main>
    );
}
