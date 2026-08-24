import { Navigate, Outlet, useLocation } from "react-router-dom";

import { useAuth } from "../hooks/useAuth";

/**
 * Renvoie vers la connexion si la session manque, en mémorisant la page visée
 * pour y revenir juste après.
 */
export default function ProtectedRoute() {

    const { estConnecte } = useAuth();
    const location = useLocation();

    if (!estConnecte) {
        return <Navigate to="/login" replace state={{ depuis: location.pathname }} />;
    }

    return <Outlet />;
}
