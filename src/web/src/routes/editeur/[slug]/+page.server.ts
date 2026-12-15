import { error } from '@sveltejs/kit';
import type { PageServerLoad } from './$types';
import { Project } from '#lib/types/Project.svelte.ts';
import { VariableType } from '#lib/types/VariableType.ts';
import { NodeType } from '#lib/types/NodeType.ts';

export const load: PageServerLoad =  ({ params }) => {
	const projectId = String(params.slug);

    if(projectId === undefined || projectId === null) {
        error(404, 'Not found');
    }

	// TODO : RECUPERER LE PROJET DU SERVEUR ICI
    // pour l'instant on sert toujours le meme projet de test
    const project: Project = new Project("Projet de test", new Date(), 1);
    project.blueprints[0].setVariable("var1", VariableType.STRING);
    project.blueprints[0].setVariable("var2", VariableType.NUMBER);
    project.blueprints[0].setVariable("var3", VariableType.BOOLEAN);

	// Même exemple que dans Test.json pour tester la compilation depuis l'éditeur
	project.blueprints[0].noeuds = [
		{
			id: '0',
			type: NodeType.EVENT_ON_START,
			children: {
				next: [{ nodeid: '1', port: 'exec' }]
			}
		},
		{
			id: '1',
			type: NodeType.IF,
			params: [{ name: 'condition', type: VariableType.BOOLEAN, value: 'true' }],
			return: [],
			children: {
				true: [{ nodeid: '2', port: 'exec' }],
				false: [{ nodeid: '3', port: 'exec' }]
			}
		},
		{
			id: '2',
			type: NodeType.DISPLAY_VALUE,
			params: [{ name: 'value', type: VariableType.STRING, value: 'La condition est vraie' }],
			return: [],
			children: {}
		},
		{
			id: '3',
			type: NodeType.DISPLAY_VALUE,
			params: [{ name: 'value', type: VariableType.STRING, value: 'La condition est fausse' }],
			return: [],
			children: {}
		}
	];

	if (project) {
		return {
            project: {
                ...project,
                blueprints: project.blueprints.map((blueprint) => ({
                    name: blueprint.name,
                    variables: blueprint.variables,
                    noeuds: blueprint.noeuds
                }))
            }
        };
	}

	error(404, 'Not found');
}
