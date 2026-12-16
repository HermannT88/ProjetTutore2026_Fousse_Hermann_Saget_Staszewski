<script lang="ts">
	import { Icon, PencilSquare, Plus, Trash } from 'svelte-hero-icons';
	import ModalManager from '#lib/components/ModalManager.ts';
	import { Blueprint } from '#lib/types/Project.svelte.ts';
	import { NOMS_RESERVES_JAVA } from '#lib/constants.ts';

	let {
		arrayDeBlueprint = $bindable(),
		nomDeLaListe
	}: { arrayDeBlueprint: Blueprint[]; nomDeLaListe: string } = $props();

	/**
	 * Ouvre la modale pour créer ou renommer le blueprint.
	 * @param {Blueprint} [blueprint] Fonction à renommer.
	 * @returns {Promise<void>}
	 */
	async function editerBlueprint(blueprint?: Blueprint) {
		const nom = await ModalManager.inputModal(
			blueprint ? `Nouveau nom de la ${nomDeLaListe}` : `Créer une nouvelle ${nomDeLaListe}`,
			blueprint?.name ?? '',
			(value) => {
				// vérifie que le nom est valide
				if (NOMS_RESERVES_JAVA.has(value)) {
					return 'Ce nom est réservé en Java.';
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
			arrayDeBlueprint = arrayDeBlueprint.map((b) => (b === blueprint ? { ...b, name: nom } : b));
		} else {
			arrayDeBlueprint = [...arrayDeBlueprint, new Blueprint(nom)];
		}
		// TODO : envoyer la création ou le renommage au serveur local
	}

	/**
	 * Retire un blueprint après confirmation.
	 * @param {Blueprint} blueprint Blueprint à supprimer.
	 * @returns {Promise<void>}
	 */
	async function supprimerBlueprint(blueprint: Blueprint) {
		const confirmed = await ModalManager.confirmModal(
			`Supprimer la ${nomDeLaListe} "${blueprint.name}" ?`,
			'Supprimer'
		);
		if (!confirmed) return;

		arrayDeBlueprint = arrayDeBlueprint.filter((b) => b !== blueprint);
		// TODO : envoyer la suppression du blueprint au serveur local
	}
</script>

{#each arrayDeBlueprint as fonction (fonction.name)}
	<div class="group flex items-center gap-2 border-violet-200">
		<p class="min-w-0 truncate text-sm text-violet-900" title={fonction.name}>{fonction.name}</p>
		<div
			class="ml-auto flex gap-1 [@media(hover:hover)]:opacity-0 group-hover:opacity-100 group-focus-within:opacity-100"
		>
			<button
				type="button"
				class="bg-transparent p-1 text-violet-900 hover:bg-violet-200"
				aria-label={`Renommer ${fonction.name}`}
				onclick={() => editerBlueprint(fonction)}
			>
				<Icon src={PencilSquare} class="size-4" aria-hidden="true" />
			</button>
			<button
				type="button"
				class="bg-transparent p-1 text-violet-900 hover:bg-violet-200"
				aria-label={`Supprimer ${fonction.name}`}
				onclick={() => supprimerBlueprint(fonction)}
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
