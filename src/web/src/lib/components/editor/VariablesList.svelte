<script lang="ts">
	import { Icon, Plus } from 'svelte-hero-icons';
	import ModalManager from '#lib/components/ModalManager.ts';
	import type { VariableType } from '#lib/types/VariableType.ts';

	let { variables = $bindable() }: { variables: Record<string, VariableType> } = $props();

	/**
	 * Ouvre la modale et ajoute la variable si elle est validée.
	 * @returns {void}
	 */
	function ajouterVariable() {
		ModalManager.createVariableModal().then((variable) => {
			if (variable) {
				variables = { ...variables, [variable.name]: variable.type };
			}
		});
	}
</script>

{#each Object.entries(variables) as [variableName, variableType]}
	<div class="flex flex-row gap-2 border-violet-200">
		<p class="text-sm text-violet-900">{variableName}</p>
		<p class="text-sm text-violet-700 ml-auto">{variableType}</p>
	</div>
{/each}

<button
	class="inline-flex items-center gap-1 px-2 bg-violet-100 text-violet-900 hover:bg-violet-200 border-2 border-violet-200"
	onclick={ajouterVariable}
>
	<Icon src={Plus} class="size-4" aria-hidden="true" />
	Ajouter une variable
</button>
