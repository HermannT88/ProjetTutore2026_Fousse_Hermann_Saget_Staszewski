<script lang="ts">
	import type { Project } from '#lib/types/Project.ts';

	let { project }: { project: Project } = $props();
</script>

<div
	class="flex flex-col items-start justify-between rounded-lg border-2 border-mauve-500 bg-mauve-400 p-4 shadow-md transition hover:shadow-lg"
>
	<div class="mb-4 flex w-full flex-row">
		<h2 class="text-xl">{project.nom}</h2>
		<p class="ml-auto text-lg">{project.date.toLocaleDateString()}</p>
	</div>
	<button> Ouvrir le projet </button>
</div>
