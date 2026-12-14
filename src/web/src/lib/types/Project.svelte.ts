import type { NodeType } from './NodeType';
import type { VariableType } from "./VariableType";

type BlueprintParameter = { name: string; type: string; value: string };

type BlueprintNode = {
    id: string;
    type: NodeType;
    params?: BlueprintParameter[];
    return?: BlueprintParameter[];
    children: { nodeid: string }[];
};

export class Blueprint {
    noeuds: BlueprintNode[] = [];
}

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
