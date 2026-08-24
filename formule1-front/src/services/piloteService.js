import { apiFetch } from "./api";

export function getPilotes(filtres = {}) {

    const parametres = new URLSearchParams();

    if (filtres.recherche) parametres.set("recherche", filtres.recherche);
    if (filtres.ecurieId) parametres.set("ecurieId", filtres.ecurieId);
    if (filtres.nationalite) parametres.set("nationalite", filtres.nationalite);

    const requete = parametres.toString();

    return apiFetch(`/api/pilotes${requete ? `?${requete}` : ""}`);
}

export function getPilote(id) {
    return apiFetch(`/api/pilotes/${id}`);
}

export function createPilote(pilote) {
    return apiFetch("/api/pilotes", {
        method: "POST",
        body: JSON.stringify(pilote),
    });
}

export function updatePilote(id, pilote) {
    return apiFetch(`/api/pilotes/${id}`, {
        method: "PUT",
        body: JSON.stringify(pilote),
    });
}

export function deletePilote(id) {
    return apiFetch(`/api/pilotes/${id}`, { method: "DELETE" });
}
