<script lang="ts">
	import ProjectCard from '#lib/components/home/ProjectCard.svelte';
	import ModalManager from '#lib/components/ModalManager.ts';
	import { Project } from '#lib/types/Project.svelte.ts';
	import { onMount } from 'svelte';
	import { api } from '#lib/services/api.ts';

	let projects = $state<Project[]>([]);

	onMount(async () => {
		const res = await api.getProjects();
		if (res) {
			projects = res.content.map(
				(p: any) => new Project(p.name, new Date(p.date), p.id)
			);
		}
	});

	async function openCreateProjectModal() {
		const project = await ModalManager.createProjectModal();
		if (project) {
			const res = await api.createProject(project.name);
			if (res) {
				projects = [...projects, project];
			}
		}
	}
</script>

<div class="h-full w-full bg-violet-50 pt-4 px-4">
	<div class="flex flex-row items-center justify-between">
		<h1 class="text-3xl text-violet-950">Mes projets</h1>
		<button onclick={openCreateProjectModal}> Créer un projet </button>
	</div>
	<br />
	{#each projects as project}
		<ProjectCard {project} />
	{/each}
</div>
