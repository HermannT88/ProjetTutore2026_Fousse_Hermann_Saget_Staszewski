<script lang="ts">
	import type { ProjectData } from '#lib/types/Project.svelte.ts';
	import { Icon, Play, UserCircle, UserPlus, XMark } from 'svelte-hero-icons';
	import ContextMenu, { Item, Divider } from 'svelte-contextmenu';
	import { goto } from '$app/navigation';
	import { page } from '$app/state';
	import { api } from '#lib/services/api.ts';

	interface Props {
		project: ProjectData | undefined;
		isConnected?: boolean;
		onLogout?: () => void;
	}

	// TODO VERIFIER LA CONNEXION DE USER
	// TODO DECONNEXION
	// TODO RECUPERER DONNEES USER POUR MENU CONTEXTUEL
	let { project, isConnected = false, onLogout }: Props = $props();

	let myMenu: { createHandler: () => (e: MouseEvent) => void } | undefined;

	const isLoginPage = $derived(page.url.pathname === '/login');
	const isSigninPage = $derived(page.url.pathname === '/signin');	

	function handleOpenMenu(e: MouseEvent) {
		myMenu?.createHandler()(e);
	}


	async function compileProject() {
		if (!project) return;

		// Le serveur refuse les blueprints vides, mais on lui laisse toujours vérifier le main
		const blueprints = [...project.fonctions, ...project.classes].filter(
			// enlève les blueprints vides pour ne pas les envoyer au serveur
			(blueprint) => blueprint.noeuds.length > 0
		);
		await api.compileProject([project.blueprint, ...blueprints]);
	}
</script>

<header
	class="relative flex h-18 w-full items-center justify-between border-b-4 border-b-violet-200 bg-violet-100 px-6 text-violet-950"
>
	<h1 class="text-2xl font-bold"><a href="/">No-Code 2D</a></h1>

	{#if project}
		<h2 class="absolute left-1/2 flex max-w-[42%] -translate-x-1/2 items-center gap-2 text-xl font-semibold">
			<span class="truncate" title={project.name}>{project.name}</span>
			<span class="text-violet-400" aria-hidden="true">/</span>
			<span class="truncate text-violet-700">
			{#if project.blueprintActif}
				{project.blueprintActif.name}
			{:else}
				{project.blueprint.name}
			{/if}
			</span>
		</h2>
	{/if}

	{#if isLoginPage}
		<h2 class="absolute left-1/2 -translate-x-1/2 text-xl font-semibold">Connexion</h2>
	{/if}

	{#if isSigninPage}
		<h2 class="absolute left-1/2 -translate-x-1/2 text-xl font-semibold">Inscription</h2>
	{/if}


	<div class="flex items-center gap-2">
		{#if project}
			<button
				type="button"
				class="inline-flex items-center gap-2 bg-green-200 border-2 border-green-100 text-violet-900 hover:bg-green-300"
				onclick={compileProject}
			>
				<Icon src={Play} solid class="size-4" aria-hidden="true" />
				Compiler
			</button>
		{/if}

		{#if !isLoginPage && !isSigninPage}
		<button
			type="button"
			onclick={handleOpenMenu}
			aria-label={isConnected ? 'Menu du compte' : 'Connexion ou inscription'}
			class="cursor-pointer rounded-full p-2 transition hover:bg-violet-800"
		>
			<Icon src={isConnected ? UserCircle : UserPlus} class="h-8 w-8" />
		</button>
		{/if}
	</div>
</header>

<ContextMenu bind:this={myMenu}>
	{#if isConnected}
		<Item>Nom</Item>
		<Item>Email</Item>
		<Divider />
		<Item onclick={() => onLogout?.()}>Déconnexion</Item>
	{:else}
		<Item onclick={() => goto('/login')}>Se connecter</Item>
		<Divider />
		<Item onclick={() => goto('/signin')}>S'inscrire</Item>
	{/if}
</ContextMenu>
