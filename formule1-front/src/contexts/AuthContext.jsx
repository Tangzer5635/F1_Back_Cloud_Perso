import { useCallback, useEffect, useMemo, useState } from "react";

import { definirGestionSessionExpiree } from "../services/api";
import { login as loginApi } from "../services/authService";
import { ContexteAuth } from "./contexteAuth";

const CLE_TOKEN = "token";

/** Lit la charge utile d'un JWT sans vérifier la signature (le serveur s'en charge). */
function lireToken(token) {

    if (!token) {
        return null;
    }

    try {
        const charge = JSON.parse(atob(token.split(".")[1]));

        if (charge.exp && charge.exp * 1000 <= Date.now()) {
            return null;
        }

        return {
            username: charge.sub,
            roles: charge.roles ?? [],
            expiration: charge.exp ? charge.exp * 1000 : null,
        };
    } catch {
        return null;
    }
}

export function AuthProvider({ children }) {

    const [token, setToken] = useState(() => {

        const stocke = localStorage.getItem(CLE_TOKEN);

        // Un jeton déjà expiré est retiré au démarrage plutôt qu'au premier 401.
        if (stocke && !lireToken(stocke)) {
            localStorage.removeItem(CLE_TOKEN);
            return null;
        }

        return stocke;
    });

    const utilisateur = useMemo(() => lireToken(token), [token]);

    const logout = useCallback(() => {
        localStorage.removeItem(CLE_TOKEN);
        setToken(null);
    }, []);

    const login = useCallback(async (username, password) => {

        const reponse = await loginApi(username, password);

        localStorage.setItem(CLE_TOKEN, reponse.token);
        setToken(reponse.token);

        return reponse;
    }, []);

    // Permet à la couche API de déconnecter proprement sur un 401.
    useEffect(() => {
        definirGestionSessionExpiree(logout);
    }, [logout]);

    // Déconnexion automatique à l'échéance exacte du jeton.
    useEffect(() => {

        if (!utilisateur?.expiration) {
            return undefined;
        }

        const minuterie = setTimeout(
            logout,
            Math.max(utilisateur.expiration - Date.now(), 0)
        );

        return () => clearTimeout(minuterie);
    }, [utilisateur, logout]);

    const valeur = useMemo(() => ({
        token,
        utilisateur,
        estConnecte: Boolean(utilisateur),
        estAdmin: utilisateur?.roles?.includes("ROLE_ADMIN") ?? false,
        login,
        logout,
    }), [token, utilisateur, login, logout]);

    return (
        <ContexteAuth.Provider value={valeur}>
            {children}
        </ContexteAuth.Provider>
    );
}
