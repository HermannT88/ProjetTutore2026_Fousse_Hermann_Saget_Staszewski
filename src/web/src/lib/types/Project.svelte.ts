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
	variables: Record<string, VariableType> = $state({});
	noeuds: BlueprintNode[] = $state([]);

	constructor(name: string){
		this.name = name;
	}

	setVariable(name: string, type: VariableType) {
		this.variables[name] = type;
	}
}

// Nécessaire pour transmettre les données du projet entre le serveur et le client sans les méthodes de la classe Project
export type ProjectData = {
	id: number, 
	name: string, 
	date: Date;
	blueprints: BlueprintData[];
};

export type BlueprintData = Pick<Blueprint, 'name' | 'variables' | 'noeuds'>;

export class Project {
	id: number;
	name: string;
	date: Date;
	blueprints: Blueprint[] = $state([new Blueprint("main")]);

	constructor(nom: string, date: Date, id: number) {
		this.name = nom;
		this.date = date;
		this.id = id;
	}
}
