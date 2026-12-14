<script lang="ts">
	import { Project } from '#lib/types/Project.ts';

	let {
		resolve
	}: {
		resolve: (project: Project | null) => void;
	} = $props();

	let name = $state('');

	function envoyer(event: SubmitEvent) {
		event.preventDefault();
		const nom = name.trim();
		if (!nom) return;
		resolve(new Project(nom, new Date()));
	}

	function annuler() {
		resolve(null);
	}
</script>

<div class="w-full max-w-md rounded-lg bg-white p-6 shadow-xl">
	<h2 class="mb-4 text-xl font-bold">Créer un projet</h2>
	<form onsubmit={envoyer}>
		<div class="mb-4">
			<label class="mb-2 block text-sm font-bold text-gray-700" for="nom">Nom du projet</label>
			<input
				bind:value={name}
				class="w-full appearance-none rounded border px-3 py-2 leading-tight text-gray-700 shadow focus:shadow-outline focus:outline-none"
				id="nom"
				type="text"
				placeholder="Nom du projet"
			/>
		</div>
		<div class="flex items-center justify-end gap-2">
			<button type="button" onclick={annuler}> Annuler </button>
			<button type="submit"> Créer </button>
		</div>
	</form>
</div>
