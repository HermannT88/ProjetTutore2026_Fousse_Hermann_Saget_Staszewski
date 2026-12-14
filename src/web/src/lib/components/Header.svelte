<script lang="ts">
	import type { Project } from '#lib/types/Project.ts';
	import { Icon, Play } from 'svelte-hero-icons';

	let { project }: { project: Project | undefined } = $props();

	function compileProject() {
		if (!project) return;
		// TODO : ENVOYER UNE REQUETE AU SERVEUR POUR COMPILER LE PROJET ACTUELLEMENT OUVERT
		const currentProjectId = project.id;
	}
</script>

<div
	class="justify-left flex h-18 w-full items-center border-b-4 border-b-violet-200 bg-violet-100 px-6 text-violet-950 relative"
>
	<h1 class="text-2xl font-bold"><a href="/">No-Code 2D</a></h1>

	<!-- Si il y a un projet actuellement ouvert (project !== undefined) alors on l'affiche dans le header -->
	{#if project}
		<h2 class="absolute left-1/2 -translate-x-1/2 text-xl font-semibold">{project.name}</h2>

		<!-- Affiche le bouton de compilation -->
		<button
			class="absolute right-4 inline-flex items-center gap-2 bg-green-200 border-2 border-green-100 text-violet-900 hover:bg-green-300"
			onclick={compileProject}
		>
			<Icon src={Play} solid class="size-4" aria-hidden="true" />
			Compiler
		</button>
	{/if}
</div>
