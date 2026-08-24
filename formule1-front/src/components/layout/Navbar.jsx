import { NavLink, useNavigate } from "react-router-dom";

import { useAuth } from "../../hooks/useAuth";

export default function Navbar() {

    const navigate = useNavigate();
    const { estConnecte, estAdmin, utilisateur, logout } = useAuth();

    const handleDeconnexion = () => {
        logout();
        navigate("/");
    };

    const classe = ({ isActive }) => `navbar-lien${isActive ? " actif" : ""}`;

    return (
        <nav className="navbar">
            <div className="navbar-contenu">

                <NavLink to="/" className="navbar-marque">
                    Grille <span>2026</span>
                </NavLink>

                <div className="navbar-liens">

                    <NavLink to="/" className={classe} end>
                        Accueil
                    </NavLink>

                    <NavLink to="/ecuries" className={classe}>
                        Écuries
                    </NavLink>

                    <NavLink to="/pilotes" className={classe}>
                        Pilotes
                    </NavLink>

                    <div className="navbar-session">

                        {estConnecte ? (
                            <>
                                <span className="navbar-identite">
                                    <strong>{utilisateur.username}</strong>
                                    {estAdmin ? " · admin" : " · lecture"}
                                </span>

                                <button
                                    type="button"
                                    className="btn btn-petit"
                                    onClick={handleDeconnexion}
                                >
                                    Se déconnecter
                                </button>
                            </>
                        ) : (
                            <NavLink to="/login" className="btn btn-petit btn-principal">
                                Se connecter
                            </NavLink>
                        )}

                    </div>

                </div>

            </div>
        </nav>
    );
}
