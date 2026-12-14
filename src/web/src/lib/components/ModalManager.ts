import { mount, unmount } from 'svelte';
import CreateProjectModal from './home/CreateProjectModal.svelte';
import type { Project } from '#lib/types/Project.ts';

/**
 * Classe utilitaire pour gérer les modales dans l'application.
 * Elle a été reprise d'un ancien projet
 */
export default class ModalManager {
	/**
	 * Ouvre la modale de création de projet.
	 *
	 * Le projet créé est retourné si l'utilisateur valide la création, sinon null est retourné.
	 */
	static async createProjectModal(): Promise<Project | null> {
		return new Promise<Project | null>((resolve) => {
			const container = document.createElement('div');
			container.classList.add('modal-wrapper');
			document.body.appendChild(container);

			const modal = mount(CreateProjectModal, {
				target: container,
				props: {
					resolve: async (project: Project | null) => {
						await unmount(modal);
						container.remove();
						resolve(project);
					}
				}
			});
		});
	}
}
