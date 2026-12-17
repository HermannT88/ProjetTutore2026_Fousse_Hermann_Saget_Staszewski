<script lang="ts">
	import type { Project } from '#lib/types/Project.svelte.ts';
	import { goto } from '$app/navigation';

	let { project }: { project: Project } = $props();

	function ouvrirProjet() {
		// ouvre la page de l'éditeur pour le projet en question
		goto(`/editeur/${project.id}`);
	}
</script>

<div
	class="flex flex-col items-start justify-between rounded-lg border-2 border-violet-200 bg-white p-4 shadow-md shadow-violet-950/5 transition hover:shadow-lg"
>
	<div class="mb-4 flex w-full flex-row">
		<h2 class="text-xl text-violet-950">{project.name}</h2>
		<p class="ml-auto text-lg text-mauve-600">{project.date.toLocaleDateString()}</p>
	</div>
	<button onclick={ouvrirProjet}> Ouvrir le projet </button>
</div>
