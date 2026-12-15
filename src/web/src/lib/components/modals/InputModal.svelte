<!-- CODE PRIS D'UN ANCIEN PROJET -->

<script lang="ts">
	import { onMount, untrack } from 'svelte';

	let {
		text,
		defaultText,
		validate,
		resolve
	}: {
		text: string;
		defaultText: string;
		validate?: (value: string) => string | undefined;
		resolve: (value: string | null) => void;
	} = $props();
	let value = $state(untrack(() => defaultText));
	let error = $state<string>();
	let dialog = $state<HTMLDialogElement>();
	let input = $state<HTMLInputElement>();

	onMount(() => {
		dialog?.showModal();
		input?.select();
	});

	/**
	 * Valide la saisie et renvoie le texte
	 * @param {SubmitEvent} event Soumission du formulaire
	 * @returns {void}
	 */
	function confirmer(event: SubmitEvent) {
		event.preventDefault();
		const trimmedValue = value.trim();
		if (!trimmedValue) return;
		error = validate?.(trimmedValue);
		if (!error) resolve(trimmedValue);
	}
</script>

<dialog
	bind:this={dialog}
	aria-label={text}
	class="m-auto w-full max-w-[min(90vw,28rem)] rounded-lg border border-violet-200 bg-white p-6 text-violet-950 shadow-xl backdrop:bg-transparent"
	oncancel={() => resolve(null)}
>
	<h2 class="mb-4 text-xl font-bold">{text}</h2>
	<form onsubmit={confirmer}>
		<input
			bind:this={input}
			bind:value
			type="text"
			aria-label={text}
			aria-invalid={Boolean(error)}
			oninput={() => (error = undefined)}
			class="w-full rounded border border-violet-300 bg-violet-50 px-3 py-2 focus:outline-2 focus:outline-violet-700"
		/>
		{#if error}
			<p role="alert" class="mt-2 text-sm text-red-700">{error}</p>
		{/if}
		<div class="mt-6 flex justify-end gap-2">
			<button
				type="button"
				class="bg-violet-100 text-violet-900 hover:bg-violet-200"
				onclick={() => resolve(null)}
			>
				Annuler
			</button>
			<button
				type="submit"
				disabled={!value.trim()}
				class="disabled:cursor-not-allowed disabled:opacity-50"
			>
				Valider
			</button>
		</div>
	</form>
</dialog>
