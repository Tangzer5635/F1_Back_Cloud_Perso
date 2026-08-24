import { apiFetch } from "./api";

export function getEcuries() {
    return apiFetch("/api/ecuries");
}

export function getPilotesEcurie(id) {
    return apiFetch(`/api/ecuries/${id}/pilotes`);
}
