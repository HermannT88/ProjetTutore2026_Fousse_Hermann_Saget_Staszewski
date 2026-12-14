<script lang="ts">
	import { VariableType } from '#lib/types/VariableType.ts';
	import { toast } from 'svelte-sonner';

	let {
		resolve
	}: {
		resolve: (variable: { name: string; type: VariableType } | null) => void;
	} = $props();

	let variableName = $state('');
	let variableType: VariableType | null = $state(null);

	function envoyer(event: SubmitEvent) {
		event.preventDefault();

		if (!variableType) {
			toast.error('Veuillez sélectionner un type de variable.');
			return;
		}

		if (!variableName.trim() || !variableType) {
			toast.error('Veuillez remplir tous les champs.');
			return;
		}

		const nom = variableName.trim();
		if (!nom || variableType === null) return;
		resolve({ name: nom, type: variableType });
	}

	function annuler() {
		resolve(null);
	}
</script>

<div
	class="w-full max-w-md rounded-lg border border-violet-200 bg-white p-6 shadow-xl shadow-violet-950/15"
>
	<h2 class="mb-4 text-xl font-bold text-violet-950">Ajouter une variable</h2>
	<form onsubmit={envoyer}>
		<div class="mb-4">
			<label class="mb-2 block text-sm font-bold text-mauve-700" for="nom">
				Nom de la variable
			</label>
			<input
				bind:value={variableName}
				class="w-full appearance-none rounded border border-violet-300 bg-violet-50 px-3 py-2 leading-tight text-mauve-950 placeholder:text-mauve-600 focus:outline-2 focus:outline-violet-700"
				id="nom"
				type="text"
				placeholder="Nom de la variable"
			/>
		</div>

		<div class="mb-4">
			<label class="mb-2 block text-sm font-bold text-mauve-700" for="type">
				Type de la variable
			</label>
			<select
				bind:value={variableType}
				class="w-full appearance-none rounded border border-violet-300 bg-violet-50 px-3 py-2 leading-tight text-mauve-950 placeholder:text-mauve-600 focus:outline-2 focus:outline-violet-700"
				id="type"
			>
				<option value={null} disabled>Choisir un type</option>
				{#each Object.values(VariableType) as type}
					<option value={type}>{type}</option>
				{/each}
			</select>
		</div>

		<div class="flex items-center justify-end gap-2">
			<button
				class="bg-violet-100 text-violet-900 hover:bg-violet-200"
				type="button"
				onclick={annuler}
			>
				Annuler
			</button>
			<button type="submit"> Ajouter </button>
		</div>
	</form>
</div>
