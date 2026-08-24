import { createContext } from "react";

/**
 * Le contexte vit dans son propre module : un fichier .jsx qui exporte
 * à la fois un composant et autre chose casse le Fast Refresh de Vite.
 */
export const ContexteAuth = createContext(null);
