<script lang="ts">
	import { Icon, UserCircle, XMark } from 'svelte-hero-icons';
	import ContextMenu, { Item, Divider } from 'svelte-contextmenu';
	import { goto } from '$app/navigation';

	interface Props {
		isConnected?: boolean;
		onLogout?: () => void;
	}

	let { isConnected = false, onLogout }: Props = $props();

	let myMenu: { createHandler: () => (e: MouseEvent) => void } | undefined;

	function handleOpenMenu(e: MouseEvent) {
		myMenu?.createHandler()(e);
	}
</script>

<header
	class="flex h-18 w-full items-center justify-between border-b-4 border-b-violet-200 bg-violet-100 px-6 text-violet-950"
>
	<a href="/" class="text-2xl font-bold">No-Code 2D</a>

	<button
		type="button"
		onclick={handleOpenMenu}
		aria-label={isConnected ? 'Menu du compte' : 'Connexion ou inscription'}
		class="cursor-pointer rounded-full p-2 transition hover:bg-violet-200"
	>
		<Icon src={isConnected ? UserCircle : XMark} class="h-8 w-8" />
	</button>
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