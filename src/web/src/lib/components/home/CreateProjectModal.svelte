<script lang="ts">
	import { Project } from '#lib/types/Project.svelte.ts';
	import { idProject } from '#lib/services/idProject.ts'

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
		const id = idProject.generateId();
		resolve(new Project(nom, new Date(), id));
	}

	function annuler() {
		resolve(null);
	}
</script>

<div
	class="w-full max-w-md rounded-lg border border-violet-200 bg-white p-6 shadow-xl shadow-violet-950/15"
>
	<h2 class="mb-4 text-xl font-bold text-violet-950">Créer un projet</h2>
	<form onsubmit={envoyer}>
		<div class="mb-4">
			<label class="mb-2 block text-sm font-bold text-mauve-700" for="nom">Nom du projet</label>
			<input
				bind:value={name}
				class="w-full appearance-none rounded border border-violet-300 bg-violet-50 px-3 py-2 leading-tight text-mauve-950 placeholder:text-mauve-600 focus:outline-2 focus:outline-violet-700"
				id="nom"
				type="text"
				placeholder="Nom du projet"
			/>
		</div>
		<div class="flex items-center justify-end gap-2">
			<button
				class="bg-violet-100 text-violet-900 hover:bg-violet-200"
				type="button"
				onclick={annuler}
			>
				Annuler
			</button>
			<button type="submit"> Créer </button>
		</div>
	</form>
</div>
