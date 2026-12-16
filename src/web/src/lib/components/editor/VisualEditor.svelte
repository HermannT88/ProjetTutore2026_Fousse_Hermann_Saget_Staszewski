<script lang="ts">
	import type { BlueprintData } from '#lib/types/Project.svelte.ts';
	import { ArrowLeft, Icon } from 'svelte-hero-icons';
	import BlueprintCanvas from './BlueprintCanvas.svelte';

	let {
		blueprint = $bindable(),
		mainBlueprint
	}: {
		blueprint: BlueprintData;
		mainBlueprint: BlueprintData;
	} = $props();

	// stockage zoom actuel
	let scale = $state(1);
	// TODO
	// liste de blocs en exemple
	let nodes = $state([
		{ id: '1', title: 'Début', x: 100, y: 100 },
		{ id: '2', title: 'Action', x: 380, y: 180 }
	]);

	// récupère id du bloc qui est drag
	let draggingId: string | null = null;
	// dernière position de la souris
	let lastX = 0;
	let lastY = 0;

	/**
	 * Début du drag - clique sur le bloc
	 * @param e
	 * @param id
	 */
	function startDrag(e: PointerEvent, id: string) {
		// si pas clic gauche alors ignore
		if (e.button !== 0) return;
		// évite de déplacer le fond
		e.stopPropagation();
		// enregistre bloc déplacé
		draggingId = id;
		lastX = e.clientX;
		lastY = e.clientY;
		// garde bloc accroché à la souris
		(e.currentTarget as HTMLElement).setPointerCapture(e.pointerId);
	}

	/**
	 * Bouge le bloc avec la souris
	 * @param e
	 */
	function moveDrag(e: PointerEvent) {
		// si pas de bloc on ignore
		if (!draggingId) return;
		// récupère bloc dans la liste
		const node = nodes.find((n) => n.id === draggingId);
		if (!node) return;

		// déplace le bloc
		node.x += (e.clientX - lastX) / scale;
		node.y += (e.clientY - lastY) / scale;
		// maj position souris
		lastX = e.clientX;
		lastY = e.clientY;
	}

	/**
	 * Fin du drag
	 */
	function endDrag() {
		draggingId = null;
	}
</script>

<!-- TODO -->
<!-- Affichage du canva -->
<div class="h-full w-full relative overflow-hidden rounded-xl border-2 border-violet-200 bg-white">
	{#if blueprint}
		<BlueprintCanvas bind:scale>
			<!-- Création div pour chaque bloc -->
			{#each nodes as node (node.id)}
				<div
					role="group"
					onpointerdown={(e) => startDrag(e, node.id)}
					onpointermove={moveDrag}
					onpointerup={endDrag}
					style:transform="translate3d({node.x}px, {node.y}px, 0)"
					class="pointer-events-auto absolute top-0 left-0 w-52 cursor-move rounded-lg border-2 border-violet-300 bg-white shadow-md"
				>
					<div class="rounded-t-md bg-violet-200 px-3 py-1.5 text-sm font-semibold text-violet-950">
						{node.title}
					</div>
					<div class="p-3 text-xs text-violet-800">
						x: {Math.round(node.x)} | y: {Math.round(node.y)} | nom du blueprint actuel : {blueprint?.name}
					</div>
				</div>
			{/each}
		</BlueprintCanvas>

		{#if blueprint.name !== mainBlueprint.name}
			<button
				type="button"
				class="absolute top-0 left-0 flex flex-row items-center justify-center gap-x-2 bg-violet-300 border-violet-200 h-10 rounded-br-2xl border-b-2 border-r-2 w-40 cursor-pointer text-violet-950"
				onclick={() => (blueprint = mainBlueprint)}
			>
				<Icon src={ArrowLeft} class="size-5" />
				Main
			</button>
		{/if}
	{:else}
		<p class="mt-4 ml-4">Aucun blueprint de sélectionné</p>
	{/if}
</div>
