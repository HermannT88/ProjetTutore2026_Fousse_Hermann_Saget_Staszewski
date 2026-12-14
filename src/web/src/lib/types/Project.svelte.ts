import type { VariableType } from "./VariableType";

export type ProjectData = Pick<Project, 'id' | 'name' | 'date' | 'variables'>;

export class Project {
    id: number;
    name: string;
    date: Date;

    variables: Record<string, VariableType> = $state({});

    constructor(nom: string, date: Date, id: number) {
        this.name = nom;
        this.date = date;
        this.id = id;
    }

    setVariable(name: string, type: VariableType) {
        this.variables[name] = type;
    }
}
