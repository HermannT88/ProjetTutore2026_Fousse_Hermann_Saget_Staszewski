import type nodes from '../../../../shared/blueprint/nodes.json';

// énumérateur de tout les types de noeuds disponibles dans le catalogue
// comme le catalogue doit être l'unique source de vérité, on utilise le fichier nodes.json pour générer l'énumérateur
export type NodeType = keyof typeof nodes;
