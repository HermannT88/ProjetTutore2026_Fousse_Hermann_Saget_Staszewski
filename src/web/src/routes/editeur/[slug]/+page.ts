import type { PageLoad } from './$types';
import { projetReactif } from '#lib/types/Project.svelte.ts';

/** Partage le même projet réactif entre l'éditeur et le bouton Compiler du header. */
export const load: PageLoad = ({ data }) => ({
	project: projetReactif(data.project)
});
