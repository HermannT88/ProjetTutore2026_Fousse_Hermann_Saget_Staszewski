<script lang="ts">
	import { Icon, PencilSquare, Plus, Trash } from 'svelte-hero-icons';
	import ModalManager from '#lib/components/ModalManager.ts';
	import { nomsTypes, type VariableType } from '#lib/types/VariableType.ts';
	import { toast } from 'svelte-sonner';

	let { variables = $bindable({}) }: { variables?: Record<string, VariableType> } = $props();

	/**
	 * Ouvre la modale et ajoute la variable si elle est validée.
	 * @returns {void}
	 */
	function ajouterVariable() {
		ModalManager.createVariableModal().then((variable) => {
			if(!variable) return;

			if(Object.hasOwn(variables, variable.name)) {
				toast.error("Une variable portant ce nom existe déjà.");
				return;
			}
			if (variable) {
				variables = { ...variables, [variable.name]: variable.type };
				// TODO : envoyer la création de la variable au serveur
			}
		});
	}

	/**
	 * Renomme la variable
	 * @param {string} name Nom actuel de la variable.
	 * @returns {Promise<void>}
	 */
	async function renommerVariable(name: string) {
		const newName = await ModalManager.inputModal('Nouveau nom de la variable', name, (value) =>
			// check si le nom est déjà utilisé
			value !== name && Object.hasOwn(variables, value) ? 'Ce nom est déjà utilisé.' : undefined
		);
		if (newName === null || newName === name) return;

		// supp l'ancien nom et ajoute le nouveau nom avec le même type
		// je la convertis en array puis en hashmap pr garder le meme ordre
		variables = Object.fromEntries(
			Object.entries(variables).map(([key, type]) => [key === name ? newName : key, type])
		);

		// TODO : envoyer l'ancien et le nouveau nom au serveur local
	}

	/**
	 * Retire une variable de la liste après confirmation.
	 * @param {string} name Nom de la variable à supprimer.
	 * @returns {Promise<void>}
	 */
	async function supprimerVariable(name: string) {
		const confirmed = await ModalManager.confirmModal(
			`Supprimer la variable « ${name} » ?`,
			'Supprimer'
		);
		if (!confirmed) return;
		const remainingVariables = { ...variables };
		delete remainingVariables[name];
		variables = remainingVariables;
		// TODO : envoyer la suppression de la variable au serveur local.
	}
</script>

{#each Object.entries(variables) as [variableName, variableType] (variableName)}
	<div class="group flex items-center gap-2 border-violet-200">
		<p class="min-w-0 truncate text-sm text-violet-900" title={variableName}>{variableName}</p>
		<p class="ml-auto text-sm text-violet-700">{nomsTypes[variableType]}</p>
		<div
			class="flex gap-1 [@media(hover:hover)]:opacity-0 group-hover:opacity-100 group-focus-within:opacity-100"
		>
			<button
				type="button"
				class="bg-transparent p-1 text-violet-900 hover:bg-violet-200"
				onclick={() => renommerVariable(variableName)}
			>
				<Icon src={PencilSquare} class="size-4" aria-hidden="true" />
			</button>
			<button
				type="button"
				class="bg-transparent p-1 text-violet-900 hover:bg-violet-200"
				onclick={() => supprimerVariable(variableName)}
			>
				<Icon src={Trash} class="size-4" aria-hidden="true" />
			</button>
		</div>
	</div>
{/each}

<button
	class="inline-flex items-center gap-1 px-2 bg-violet-100 text-violet-900 hover:bg-violet-200 border-2 border-violet-200"
	onclick={ajouterVariable}
>
	<Icon src={Plus} class="size-4" aria-hidden="true" />
	Ajouter une variable
</button>
