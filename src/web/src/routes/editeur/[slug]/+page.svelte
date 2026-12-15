<script lang="ts">
	import { Icon, Plus } from 'svelte-hero-icons';
	import type { PageProps } from './$types';
	import VariablesList from '#lib/components/editor/VariablesList.svelte';
	import VisualEditor from '#lib/components/editor/VisualEditor.svelte';

	// le projet est chargé depuis le serveur via le load function dans +page.server.ts
	// data ici est le projet
	let { data }: PageProps = $props();
	let variables = $derived(data.project.variables);
</script>

<div class="w-full h-full grid-cols-2 grid" id="editor">
	<!-- L'éditeur est partagé en deux colonnes : celle de gauche contient elle meme deux sections -->
	<section class="flex flex-col gap-4 border-r-4 border-r-violet-200 bg-violet-50 p-4">
		<!-- La première section contient les boutons de l'éditeur -->
		<div class="flex flex-row gap-2">
			<button
				class="inline-flex items-center gap-1 px-2 bg-violet-100 text-violet-900 hover:bg-violet-200 border-2 border-violet-200"
			>
				<Icon src={Plus} class="size-4" aria-hidden="true" />
				Noeud
			</button>
			<button
				class="inline-flex items-center gap-1 px-2 bg-violet-100 text-violet-900 hover:bg-violet-200 border-2 border-violet-200"
			>
				<Icon src={Plus} class="size-4" aria-hidden="true" />
				Fonction
			</button>
		</div>
		<!-- La deuxième section contient les variables du blueprint -->
		<div class="flex flex-col gap-2 border-t-4 border-t-violet-200 pt-2">
			<VariablesList bind:variables />
		</div>
	</section>

	<!-- La deuxième colonne contient le canvas de l'éditeur -->
	<div class="flex flex-col gap-4 bg-violet-50 p-4">
		<VisualEditor project = {data.project}/>
	</div>
</div>

<style>
	/* La première colonne fait 245px, la deuxieme prend le reste de l'espace */
	#editor {
		grid-template-columns: 345px 1fr;
	}
</style>
