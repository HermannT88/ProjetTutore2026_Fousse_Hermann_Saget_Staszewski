<script lang="ts">
    import type { Project } from '#lib/types/Project.svelte.ts';
    import BlueprintCanvas from './BlueprintCanvas.svelte';

    // prend les champs de projet sans méthode setVariable
    interface Props {
        project: Omit<Project, 'setVariable'>;
    }

    let { project }: Props = $props();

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
<div class="h-full w-full overflow-hidden rounded-xl border-2 border-violet-200 bg-white">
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
					x: {Math.round(node.x)} | y: {Math.round(node.y)}
				</div>
			</div>
		{/each}
	</BlueprintCanvas>
</div>