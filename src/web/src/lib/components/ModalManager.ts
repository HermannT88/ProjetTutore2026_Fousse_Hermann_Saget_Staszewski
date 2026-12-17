import { mount, unmount, type Component } from 'svelte';
import CreateProjectModal from './home/CreateProjectModal.svelte';
import CreateVariableModal from './editor/CreateVariableModal.svelte';
import ConfirmModal from './modals/ConfirmModal.svelte';
import InputModal from './modals/InputModal.svelte';
import type { Project } from '#lib/types/Project.svelte.ts';
import type { VariableType } from '#lib/types/VariableType.ts';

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
		return this.open(CreateProjectModal, {});
	}

	/**
	 * Ouvre la modale de création de variable.
	 *
	 * La variable créée est retournée si l'utilisateur valide la création, sinon null est retourné.
	 */
	static async createVariableModal(): Promise<{ name: string; type: VariableType } | null> {
		return this.open(CreateVariableModal, {});
	}

	/**
	 * Demande de confirmer une action.
	 * @param {string} text Message de confirmation.
	 * @param {string} confirmLabel Libellé du bouton de confirmation.
	 * @returns {Promise<boolean>} Vrai si l'action est confirmée.
	 */
	static confirmModal(text: string, confirmLabel = 'Confirmer'): Promise<boolean> {
		return this.open(ConfirmModal, { text, confirmLabel });
	}

	/**
	 * Demande une valeur textuelle préremplie.
	 * @param {string} text Libellé de la saisie.
	 * @param {string} defaultText Valeur proposée à l'ouverture.
	 * @param {(value: string) => string | undefined} [validate] Renvoie un message si la saisie est invalide.
	 * @returns {Promise<string | null>} Texte validé ou null en cas d'annulation.
	 */
	static inputModal(
		text: string,
		defaultText = '',
		validate?: (value: string) => string | undefined
	): Promise<string | null> {
		return this.open(InputModal, { text, defaultText, validate });
	}

	/**
	 * Monte une modale et retire son conteneur après la réponse.
	 * @template Result, Props
	 * @param {Component<Props & { resolve: (value: Result) => void }>} component Modale à afficher.
	 * @param {Props} props Propriétés de la modale.
	 * @returns {Promise<Result>} Réponse de la modale.
	 */
	private static open<Result, Props extends Record<string, unknown>>(
		component: Component<Props & { resolve: (value: Result) => void }>,
		props: Props
	): Promise<Result> {
		return new Promise((resolve) => {
			const container = document.createElement('div');
			container.classList.add('modal-wrapper');
			document.body.appendChild(container);

			const modal = mount(component, {
				target: container,
				props: {
					...props,
					resolve: async (value: Result) => {
						await unmount(modal);
						container.remove();
						resolve(value);
					}
				}
			});
		});
	}
}
