import type { NodeType } from './NodeType';
import type { VariableType } from './VariableType';

// représente une donnée en entrée ou en sortie d'un noeud
type BlueprintParameter = { name: string; type: string; source: string | BlueprintPort };

// représente le noeud d'un blueprint
type BlueprintNode = {
	id: string;
	type: NodeType;
	params?: BlueprintParameter[];
	return?: BlueprintParameter[];
	// Pour chaque sortie, on garde les entrées auxquelles elle est reliée
	children: Record<string, BlueprintPort[]>;
};

// référence à un port d'un noeud dans le blueprint (ex: le port de sortie du noeud addition)
type BlueprintPort = { nodeid: string; port: string };

export class Blueprint {
	name: string;
	variables: Record<string, VariableType> = $state({});
	noeuds: BlueprintNode[] = $state([]);

	constructor(name: string) {
		this.name = name;
	}

	setVariable(name: string, type: VariableType) {
		this.variables[name] = type;
	}
}

// SvelteKit transmet les données des blueprints sans leurs méthodes.
export type BlueprintData = Pick<Blueprint, 'name' | 'variables' | 'noeuds'>;
export type ProjectData = Pick<Project, 'id' | 'name' | 'date'> & {
	blueprint: BlueprintData;
	blueprintActif?: BlueprintData;
	fonctions: BlueprintData[];
	classes: BlueprintData[];
};

/**
 * Rend les données de la page réactives sans copier le projet lu par le header.
 * @param {ProjectData} project Projet chargé par SvelteKit.
 * @returns {ProjectData} Projet modifiable dans l'éditeur.
 */
export function projetReactif(project: ProjectData) {
	const editable = $state({ ...project, blueprintActif: project.blueprint });
	editable.blueprintActif = editable.blueprint;
	return editable;
}

export class Project {
	id: number;
	name: string;
	date: Date;
	blueprint = new Blueprint('main');
	fonctions: Blueprint[] = $state([]);
	classes: Blueprint[] = $state([]);

	constructor(nom: string, date: Date, id: number) {
		this.name = nom;
		this.date = date;
		this.id = id;
	}
}
