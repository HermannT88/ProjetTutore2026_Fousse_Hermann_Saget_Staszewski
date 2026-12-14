import { error } from '@sveltejs/kit';
import type { PageServerLoad } from './$types';
import { Project } from '#lib/types/Project.ts';

export const load: PageServerLoad =  ({ params }) => {
	const projectId = String(params.slug);

    if(projectId === undefined || projectId === null) {
        error(404, 'Not found');
    }

	// TODO : RECUPERER LE PROJET DU SERVEUR ICI
    // pour l'instant on sert toujours le meme projet de test
    const project: Project = new Project("Projet de test", new Date(), 1);
	if (project) {
		return { project: { ...project } };
	}

	error(404, 'Not found');
}
