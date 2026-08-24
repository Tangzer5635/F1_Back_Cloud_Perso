import { useContext } from "react";

import { ContexteAuth } from "../contexts/contexteAuth";

export function useAuth() {

    const contexte = useContext(ContexteAuth);

    if (!contexte) {
        throw new Error("useAuth doit être appelé dans un composant enfant de AuthProvider.");
    }

    return contexte;
}
