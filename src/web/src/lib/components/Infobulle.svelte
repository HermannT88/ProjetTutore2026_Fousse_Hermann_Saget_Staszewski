<script lang="ts">
	import { Icon, InformationCircle } from 'svelte-hero-icons';

	let { label, texte }: { label: string; texte: string } = $props();
	const id = $props.id();
	let bouton: HTMLButtonElement;
	let position = $state<DOMRect>();

	// On positionne l'infobulle par rapport à la fenêtre pour éviter qu'elle soit coupée par la liste
	$effect(() => {
		if (!position) return;
		const controleur = new AbortController();

		// si on scroll on ferme l'infobulle sinon elle reste affiché cest bizarre
		window.addEventListener('scroll', () => (position = undefined), {
			capture: true,
			signal: controleur.signal
		});
		return () => controleur.abort();
	});
</script>

<button
	bind:this={bouton}
	type="button"
	class="shrink-0 p-1 bg-transparent text-violet-500 hover:bg-violet-100 hover:text-violet-800 cursor-help"
	aria-label={'Informations sur ' + label}
	aria-describedby={id}
	// qd on entre dans le bouton on récupère sa position pour afficher l'infobulle à coté
	onmouseenter={() => (position = bouton.getBoundingClientRect())}
	// qd on quitte le i on cache l'infobulle
	onmouseleave={() => (position = undefined)}
	// qd on clique dessus on affiche l'infobulle
	onfocus={() => (position = bouton.getBoundingClientRect())}
	// et on la cache qd on clique ailleurs
	onblur={() => (position = undefined)}
	onkeydown={(event) => {
		// escape pr fermer l'infobulle aussi
		if (event.key === 'Escape') position = undefined;
	}}
>
	<Icon src={InformationCircle} class="size-4" aria-hidden="true" />
</button>

<span
	{id}
	role="tooltip"
	hidden={!position}
	class="pointer-events-none fixed z-50 w-56 -translate-y-1/2 rounded-lg bg-violet-950 px-3 py-2 text-sm text-white shadow-lg"
	// style:top et style:left permettent de set une variable css dynamique pour positionner l'infobulle par rapport au bouton
	style:top={position && `${position.top + position.height / 2}px`}
	style:left={position &&
		(position.right + 230 <= window.innerWidth
			? `${position.right + 6}px`
			: `max(4px, calc(${position.left - 6}px - 14rem))`)}
>
	{texte}
</span>
