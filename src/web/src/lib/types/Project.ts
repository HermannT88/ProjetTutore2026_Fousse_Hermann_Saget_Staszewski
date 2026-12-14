import type { VariableType } from "./VariableType";

export class Project {
    id: number;
    name: string;
    date: Date;

    variables: Record<string, VariableType> = {};

    constructor(nom: string, date: Date, id: number) {
        this.name = nom;
        this.date = date;
        this.id = id;
    }
}