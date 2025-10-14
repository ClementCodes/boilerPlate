export interface Carte {
    id: number;
    titre: string;
    description: string;
}

export interface Liste {
    id: number;
    nom: string;
    cartes: Carte[];
}

export interface Tableau {
    id: number;
    nom: string;
    listes: Liste[];
}