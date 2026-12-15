<script lang="ts">
	import './layout.css';
	import favicon from '#lib/assets/favicon.svg';
	import type { LayoutProps } from './$types';
	import Header from '#lib/components/Header.svelte';
	import { page } from '$app/state';
	import { Toaster } from 'svelte-sonner';

	let { children }: LayoutProps = $props();
</script>

<svelte:head>
	<link rel="icon" href={favicon} />
</svelte:head>

<Toaster />

<div class="h-screen w-full">
	<Header project={page.data.project} />
	<div class="-mt-18 pt-18 h-full">
		{@render children()}
	</div>
</div>
