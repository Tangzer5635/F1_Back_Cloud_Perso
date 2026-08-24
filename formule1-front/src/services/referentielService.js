import { apiFetch } from "./api";

/** La liste des nationalités vient de l'enum côté serveur : une seule source de vérité. */
export function getPays() {
    return apiFetch("/api/pays");
}

export function getStats() {
    return apiFetch("/api/stats");
}
