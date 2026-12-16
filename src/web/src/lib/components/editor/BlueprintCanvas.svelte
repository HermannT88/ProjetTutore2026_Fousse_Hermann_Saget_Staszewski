<script lang="ts">
    // Snippet : composant qui accepte HTML à l'intérieur des balises 
	import type { Snippet } from 'svelte';

    // ce que le parent peut donner au canva
	interface Props {
        // niveau de zoom
		scale?: number;
        // contenu HTML
		children?: Snippet;
	}

    // recup zoom mis a 100% par défaut
	let { scale = $bindable(1), children }: Props = $props();

    // contient div du canva quand affichée
	let container: HTMLDivElement | undefined;
    // vue vers la droite
	let offsetX = $state(0);
    // vue vers le bas
	let offsetY = $state(0);
    // true quand glissement du fond
	let isPanning = $state(false);
    // position de la souris avant le dernier mouvement 
	let lastX = 0;
	let lastY = 0;

    /**
     * Zoom de la molette 
     * @param e
     */
	function onWheel(e: WheelEvent) {
        // si div existe pas alors arret
		if (!container) return;
        // empeche page de scroller avec la molette
		e.preventDefault();

        // position du canva sur l'écran 
		const rect = container.getBoundingClientRect();
        // calcul souris par rapport a bord gauche canva
		const mouseX = e.clientX - rect.left;
        // calcul souris par rapport a bord haut canva
		const mouseY = e.clientY - rect.top;

		// zoom de 10% vers le haut
        // dézoom de 10% vers le bas
		const factor = e.deltaY < 0 ? 1.1 : 0.9;
        // zoom global entre 20 et 300%
		const newScale = Math.min(3, Math.max(0.2, scale * factor));
		// calcul de combien le zoom a changé 
        const ratio = newScale / scale;

		// garde le point sous la souris immobile
		offsetX = mouseX - (mouseX - offsetX) * ratio;
		offsetY = mouseY - (mouseY - offsetY) * ratio;
        // applique le nouveau zoom
		scale = newScale;
	}

    /**
     * Déplacement à la souris 
     * @param e
     */
	function onPointerDown(e: PointerEvent) {
		if (!container) return;
		// clic gauche sur le fond vide mais clic sur noeud alors ignore
		if (e.button === 2 && e.target !== container) return;
        //  non clic droit alors ignore 
		if (e.button !== 2) return;

        // active le déplacement
		isPanning = true;
        // enregistre point de départ de la souris
		lastX = e.clientX;
		lastY = e.clientY;
        // continue suivi souris meme si sortie cadre
		container.setPointerCapture(e.pointerId);
	}

    /**
     * Déplace la vue pendant que la souris bouge
     * @param e
     */
	function onPointerMove(e: PointerEvent) {
		if (!isPanning) return;
        // ajout nb de pixels parcourus
		offsetX += e.clientX - lastX;
		offsetY += e.clientY - lastY;
        // met à jour dernière position connue
		lastX = e.clientX;
		lastY = e.clientY;
	}

    /**
     * Arrêt du déplacement 
     */
	function onPointerUp() {
		isPanning = false;
	}

    /**
     * Remet vue à son état de base
     */
	function reset() {
		offsetX = 0;
		offsetY = 0;
		scale = 1;
	}
</script>

<!-- Cadre qui relit tout -->
<div
	bind:this={container}
	role="application"
	onwheel={onWheel}
	onpointerdown={onPointerDown}
	onpointermove={onPointerMove}
	onpointerup={onPointerUp}
	oncontextmenu={(e) => e.preventDefault()}
	onpointercancel={onPointerUp}
	style:background-position="{offsetX}px {offsetY}px"
	style:background-size="{50 * scale}px {50 * scale}px"
	style:background-image="linear-gradient(to right, #ddd6fe 1px, transparent 1px), linear-gradient(to bottom, #ddd6fe 1px, transparent 1px)"
	class="relative h-full w-full overflow-hidden bg-violet-50/40 select-none"
	class:cursor-grabbing={isPanning}
>
	<!-- Tout ce qu'on met dans le canvas bouge et zoome ici -->
	<div
		class="pointer-events-none absolute top-0 left-0 origin-top-left"
		style:transform="translate3d({offsetX}px, {offsetY}px, 0) scale({scale})"
	>
    <!-- Affiche tout ce qu'il ya entre les div de blueprintcanva -->
		{@render children?.()}
	</div>

	<!-- Bouton pour voir le zoom et recentrer -->
	<button
		type="button"
		onclick={reset}
		class="absolute right-4 bottom-4 cursor-pointer rounded-lg border border-violet-200 bg-white px-3 py-1.5 text-sm font-medium text-violet-950 shadow-sm hover:bg-violet-100"
	>
		{Math.round(scale * 100)}%
	</button>
</div>