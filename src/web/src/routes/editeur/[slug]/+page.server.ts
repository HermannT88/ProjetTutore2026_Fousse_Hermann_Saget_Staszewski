import { error } from '@sveltejs/kit';
import type { PageServerLoad } from './$types';
import { Project } from '#lib/types/Project.svelte.ts';
import { VariableType } from '#lib/types/VariableType.ts';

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
