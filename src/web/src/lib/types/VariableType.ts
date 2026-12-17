export enum VariableType {
	STRING = 'string',
	NUMBER = 'number',
	BOOLEAN = 'boolean',
	ARRAY = 'array',
	LIST = 'list'
}

// Noms affichés sur l'UI pour éviter d'afficher des noms
// techniques aux utilisateurs
export const nomsTypes: Record<VariableType, string> = {
	[VariableType.STRING]: 'Chaîne de caractères',
	[VariableType.NUMBER]: 'Nombre',
	[VariableType.BOOLEAN]: 'Booléen',
	[VariableType.ARRAY]: 'Tableau',
	[VariableType.LIST]: 'Liste'
};
