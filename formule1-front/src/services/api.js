const API_URL = import.meta.env.VITE_API_URL ?? "http://localhost:8081";

/**
 * Erreur porteuse du statut HTTP et des erreurs de champ renvoyées par l'API,
 * pour que les formulaires puissent les afficher au bon endroit.
 */
export class ApiError extends Error {
    constructor(message, status, champs) {
        super(message);
        this.name = "ApiError";
        this.status = status;
        this.champs = champs ?? null;
    }
}

let surSessionExpiree = null;

/** Branché une fois par AuthContext : évite un window.location.href brutal. */
export function definirGestionSessionExpiree(callback) {
    surSessionExpiree = callback;
}

export async function apiFetch(endpoint, options = {}) {

    const token = localStorage.getItem("token");

    const headers = {
        "Content-Type": "application/json",
        ...options.headers,
    };

    if (token) {
        headers.Authorization = `Bearer ${token}`;
    }

    let response;

    try {
        response = await fetch(`${API_URL}${endpoint}`, { ...options, headers });
    } catch {
        throw new ApiError(
            "Le serveur ne répond pas. Vérifiez que l'API est démarrée sur " + API_URL + ".",
            0
        );
    }

    if (response.status === 204) {
        return null;
    }

    const corps = await lireCorps(response);

    if (response.ok) {
        return corps;
    }

    if (response.status === 401 && token) {
        surSessionExpiree?.();
    }

    throw new ApiError(
        corps?.message ?? messageParDefaut(response.status),
        response.status,
        corps?.champs
    );
}

async function lireCorps(response) {

    const type = response.headers.get("content-type") ?? "";

    if (!type.includes("application/json")) {
        return null;
    }

    try {
        return await response.json();
    } catch {
        return null;
    }
}

function messageParDefaut(status) {

    if (status === 401) {
        return "Session expirée. Reconnectez-vous.";
    }

    if (status === 403) {
        return "Cette action demande le rôle ADMIN.";
    }

    if (status === 404) {
        return "Ressource introuvable.";
    }

    return `Erreur ${status}.`;
}
