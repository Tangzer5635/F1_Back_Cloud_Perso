import { apiFetch } from "./api";

export function login(username, password) {
    return apiFetch("/api/auth/login", {
        method: "POST",
        body: JSON.stringify({ username, password }),
    });
}

export function moi() {
    return apiFetch("/api/auth/moi");
}
