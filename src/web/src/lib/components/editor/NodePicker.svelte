<script lang="ts">
	import nodes from '../../../../../shared/blueprint/nodes.json';
	import Infobulle from '#lib/components/Infobulle.svelte';

	let search = $state('');

	// toutes les catégories de noeud qu'on a
	const categories: Record<string, string> = {
		EVENTS: 'Événements',
		CONTROL: 'Structures de contrôle',
		DATA: 'Variables et données',
		OPERATIONS: 'Calculs et logique',
		FUNCTIONS: 'Fonctions',
		GRID: 'Grille',
		DISPLAY: 'Affichage'
	};

	// contient seulement les noeuds qui correspondent à la recherche
	const noeudAfficher = $derived.by(() => {
		const searchLower = search.trim().toLowerCase();
		return Object.values(nodes).filter((noeud) => {
			return (
				noeud.label.toLowerCase().includes(searchLower) ||
				noeud.description.toLowerCase().includes(searchLower)
			);
		});
	});

	// créer les groupes de noeuds par catégorie pour les afficher dans le selecteur
	const groupes = $derived(Object.groupBy(noeudAfficher, (noeud) => noeud.category));
</script>

<div
	class="w-75 max-h-[min(400px,65dvh)] overflow-y-auto bg-white border-2 border-violet-300 rounded-xl shadow-lg"
>
	<input
		type="text"
		bind:value={search}
		placeholder="Rechercher un noeud..."
		class="w-full p-2 border-b-2 border-violet-300 focus:outline-none focus:ring-2 focus:ring-violet-400"
		{@attach (input) => input.focus()} // au lieu de autofocus car c'est pas handle par svelte
	/>

	{#each Object.entries(groupes) as [categorie, noeuds]}
		<h3 class="bg-violet-100 px-3 py-1.5 text-sm font-bold text-violet-900">
			{categories[categorie] ?? categorie}
		</h3>
		<ul class="py-1">
			{#each noeuds as noeud}
				<li class="flex items-center justify-between gap-2 px-3 py-1 text-sm hover:bg-violet-50">
					{noeud.label}
					<Infobulle label={noeud.label} texte={noeud.description} />
				</li>
			{/each}
		</ul>
	{/each}
</div>
