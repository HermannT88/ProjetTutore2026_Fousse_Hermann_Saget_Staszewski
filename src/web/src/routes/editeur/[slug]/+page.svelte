<script lang="ts">
	import { Icon, Plus } from 'svelte-hero-icons';
	import type { PageProps } from './$types';
	import BlueprintList from '#lib/components/editor/BlueprintList.svelte';
	import VariablesList from '#lib/components/editor/VariablesList.svelte';
	import NodePicker from '#lib/components/editor/NodePicker.svelte';
	import VisualEditor from '#lib/components/editor/VisualEditor.svelte';
	import type { Blueprint } from '#lib/types/Project.svelte.ts';
	import { onMount } from 'svelte';

	// le projet est chargé depuis le serveur via le load function dans +page.server.ts
	// data ici est le projet
	let { data }: PageProps = $props();
	let variables = $derived(data.project.variables);
	let fonctions = $derived(data.project.fonctions);
	let classes = $derived(data.project.classes);
	let nodePickerOuvert = $state(false);

	let blueprintAfficher = $state<Blueprint | null>(null);

	onMount(() => {
		// par défaut le blueprint affiché est celui du main (le principale)
		blueprintAfficher = data.project.blueprint;
	});
</script>

<div class="w-full h-full grid-cols-2 grid" id="editor">
	<!-- L'éditeur est partagé en deux colonnes : celle de gauche contient elle-même quatres sections -->
	<section class="flex flex-col gap-4 border-r-4 border-r-violet-200 bg-violet-50 p-4">
		<!-- La première section contient les boutons de l'éditeur -->
		<div class="flex flex-row gap-2">
			<div class="relative">
				<button
					class="inline-flex items-center gap-1 px-2 bg-violet-100 text-violet-900 hover:bg-violet-200 border-2 border-violet-200"
					aria-expanded={nodePickerOuvert}
					onclick={() => (nodePickerOuvert = !nodePickerOuvert)}
				>
					<Icon src={Plus} class="size-4" aria-hidden="true" />
					Noeud
				</button>
				<!-- Le sélecteur s'affiche sous le bouton quand il est ouvert -->
				{#if nodePickerOuvert}
					<div class="absolute top-full left-0 z-10 mt-2">
						<NodePicker />
					</div>
				{/if}
			</div>
		</div>
		<!-- La deuxième section contient les variables du blueprint -->
		<div class="flex flex-col gap-2 border-t-4 border-t-violet-200 pt-2">
			<VariablesList bind:variables />
		</div>
		<!-- La troisième section contient les fonctions du blueprint -->
		<div class="flex flex-col gap-2 border-t-4 border-t-violet-200 pt-2">
			<BlueprintList
				bind:arrayDeBlueprint={fonctions}
				nomDeLaListe="fonction"
				bind:blueprintSelectionne={blueprintAfficher}
			/>
		</div>
		<!-- La quatrième section contient les classes du blueprint -->
		<div class="flex flex-col gap-2 border-t-4 border-t-violet-200 pt-2">
			<BlueprintList
				bind:arrayDeBlueprint={classes}
				nomDeLaListe="classe"
				bind:blueprintSelectionne={blueprintAfficher}
			/>
		</div>
	</section>

	<!-- La deuxième colonne contient le canvas de l'éditeur -->
	<div class="flex flex-col gap-4 bg-violet-50 p-4">
		<VisualEditor bind:blueprint={blueprintAfficher} mainBlueprint={data.project.blueprint} />
	</div>
</div>

<style>
	/* La première colonne fait 345px, la deuxieme prend le reste de l'espace */
	#editor {
		grid-template-columns: 345px 1fr;
	}
</style>
