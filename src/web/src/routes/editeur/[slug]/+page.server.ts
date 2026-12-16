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
    project.setVariable("var1", VariableType.STRING);
    project.setVariable("var2", VariableType.NUMBER);
    project.setVariable("var3", VariableType.BOOLEAN);

	if (project) {
		// SvelteKit attend des objets simples pour chaque blueprint
		return {
			project: {
				...project,
				variables: project.variables,
				blueprint: { ...project.blueprint },
				fonctions: project.fonctions.map(fonction => ({ ...fonction })),
				classes: project.classes.map(classe => ({ ...classe }))
			}
		};
	}

	error(404, 'Not found');
}
