import type { NodeType } from './NodeType';
import type { VariableType } from './VariableType';

// représente une donnée en entrée ou en sortie d'un noeud
type BlueprintParameter = { name: string; type: string; value: string };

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

	/**
	 * @param {string} name Nom du blueprint dans le projet.
	 */
	constructor(name: string) {
		this.name = name;
	}

	noeuds: BlueprintNode[] = [];
}

// Nécessaire pour transmettre les données du projet entre le serveur et le client sans les méthodes de la classe Project
export type ProjectData = Pick<Project, 'id' | 'name' | 'date' | 'variables' | 'blueprint' | 'fonctions' | 'classes'>;

export class Project {
	id: number;
	name: string;
	date: Date;

	variables: Record<string, VariableType> = $state({});
	blueprint = new Blueprint('main');
	fonctions: Blueprint[] = [];
	classes: Blueprint[] = [];

	constructor(nom: string, date: Date, id: number) {
		this.name = nom;
		this.date = date;
		this.id = id;
	}

	setVariable(name: string, type: VariableType) {
		this.variables[name] = type;
	}
}
