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
};

// référence à un port d'un noeud dans le blueprint (ex: le port de sortie du noeud addition)
type BlueprintPort = { nodeid: string; port: string };

// connexion entre le port de sortie d'un noeud et le port d'entrée d'un autre
// Exemple de connexion de données : le résultat d'une addition utilisé dans une multiplication
// Exemple de connexion d'exécution : changer la couleur d'une cellule puis exécuter un IF
type BlueprintConnection = { from: BlueprintPort; to: BlueprintPort };

export class Blueprint {
	noeuds: BlueprintNode[] = [];
	connections: BlueprintConnection[] = [];
}

// Nécessaire pour transmettre les données du projet entre le serveur et le client sans les méthodes de la classe Project
export type ProjectData = Pick<Project, 'id' | 'name' | 'date' | 'variables' | 'blueprint'>;

export class Project {
	id: number;
	name: string;
	date: Date;

	variables: Record<string, VariableType> = $state({});
	blueprint = new Blueprint();

	constructor(nom: string, date: Date, id: number) {
		this.name = nom;
		this.date = date;
		this.id = id;
	}

	setVariable(name: string, type: VariableType) {
		this.variables[name] = type;
	}
}
