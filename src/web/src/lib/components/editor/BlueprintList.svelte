<script lang="ts">
	import { Icon, PencilSquare, Plus, Trash } from 'svelte-hero-icons';
	import ModalManager from '#lib/components/ModalManager.ts';
	import type { BlueprintData } from '#lib/types/Project.svelte.ts';
	import { NOMS_RESERVES } from '#lib/constants.ts';

	let {
		arrayDeBlueprint = $bindable(),
		nomDeLaListe,
		mainBlueprint,
		blueprintSelectionne = $bindable<BlueprintData>()
	}: {
		arrayDeBlueprint: BlueprintData[];
		nomDeLaListe: string;
		mainBlueprint: BlueprintData;
		blueprintSelectionne: BlueprintData;
	} = $props();

	/**
	 * Ouvre la modale pour créer ou renommer le blueprint.
	 * @param {BlueprintData} [blueprint] Fonction à renommer.
	 * @returns {Promise<void>}
	 */
	async function editerBlueprint(blueprint?: BlueprintData) {
		const nom = await ModalManager.inputModal(
			blueprint ? `Nouveau nom de la ${nomDeLaListe}` : `Créer une nouvelle ${nomDeLaListe}`,
			blueprint?.name ?? '',
			(value) => {
				// vérifie que le nom est valide
				if (NOMS_RESERVES.has(value)) {
					return "Ce nom est réservé en Java ou par l'application";
				}
				// vérifie que le nom est pas déjà utilisé
				if (arrayDeBlueprint.some((b) => b !== blueprint && b.name === value)) {
					return 'Ce nom est déjà utilisé.';
				}
			}
		);
		if (!nom || nom === blueprint?.name) return;

		// On garde les noeuds existants lors du renommage
		if (blueprint) {
			blueprint.name = nom;
		} else {
			arrayDeBlueprint = [...arrayDeBlueprint, { name: nom, variables: {}, noeuds: [] }];
		}
		// TODO : envoyer la création ou le renommage au serveur local
	}

	/**
	 * Retire un blueprint après confirmation.
	 * @param {BlueprintData} blueprint Blueprint à supprimer.
	 * @returns {Promise<void>}
	 */
	async function supprimerBlueprint(blueprint: BlueprintData) {
		const confirmed = await ModalManager.confirmModal(
			`Supprimer la ${nomDeLaListe} "${blueprint.name}" ?`,
			'Supprimer'
		);
		if (!confirmed) return;

		if (blueprintSelectionne === blueprint) blueprintSelectionne = mainBlueprint;
		arrayDeBlueprint = arrayDeBlueprint.filter((b) => b !== blueprint);
		// TODO : envoyer la suppression du blueprint au serveur local
	}
</script>

{#each arrayDeBlueprint as blueprint (blueprint.name)}
	<div class="group flex items-center gap-2 border-violet-200">
		<button
			type="button"
			class="min-w-0 truncate bg-transparent p-0 text-sm text-violet-900 hover:underline cursor-pointer"
			style:font-weight={blueprintSelectionne === blueprint ? 'bold' : 'normal'}
			onclick={() => (blueprintSelectionne = blueprint)}
			title={blueprint.name}
		>
			{blueprint.name}
		</button>
		<div
			class="ml-auto flex gap-1 [@media(hover:hover)]:opacity-0 group-hover:opacity-100 group-focus-within:opacity-100"
		>
			<button
				type="button"
				class="bg-transparent p-1 text-violet-900 hover:bg-violet-200"
				aria-label={`Renommer ${blueprint.name}`}
				onclick={() => editerBlueprint(blueprint)}
			>
				<Icon src={PencilSquare} class="size-4" aria-hidden="true" />
			</button>
			<button
				type="button"
				class="bg-transparent p-1 text-violet-900 hover:bg-violet-200"
				aria-label={`Supprimer ${blueprint.name}`}
				onclick={() => supprimerBlueprint(blueprint)}
			>
				<Icon src={Trash} class="size-4" aria-hidden="true" />
			</button>
		</div>
	</div>
{/each}

<button
	class="inline-flex items-center gap-1 px-2 bg-violet-100 text-violet-900 hover:bg-violet-200 border-2 border-violet-200"
	onclick={() => editerBlueprint()}
>
	<Icon src={Plus} class="size-4" aria-hidden="true" />
	Ajouter une {nomDeLaListe}
</button>
