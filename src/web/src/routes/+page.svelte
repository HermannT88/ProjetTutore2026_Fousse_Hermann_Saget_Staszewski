<script>
	import ProjectCard from '#lib/components/home/ProjectCard.svelte';
	import { Project } from '#lib/types/Project.ts';
</script>

<div class="h-full w-full bg-mauve-200 pt-4 px-4">
	<div class="flex flex-row items-center justify-between">
		<h1 class="text-3xl">Mes projets</h1>
		<button> Créer un projet </button>
	</div>
	<br />
	<ProjectCard project={new Project('Projet 1', new Date())} />
</div>
