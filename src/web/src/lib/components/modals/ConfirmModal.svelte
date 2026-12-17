<!-- CODE PRIS D'UN ANCIEN PROJET -->

<script lang="ts">
	import { onMount } from 'svelte';

	let {
		text,
		confirmLabel,
		resolve
	}: {
		text: string;
		confirmLabel: string;
		resolve: (confirmed: boolean) => void;
	} = $props();
	let dialog = $state<HTMLDialogElement>();

	onMount(() => dialog?.showModal());
</script>

<dialog
	bind:this={dialog}
	aria-label="Confirmation"
	class="m-auto w-full max-w-[min(90vw,28rem)] rounded-lg border border-violet-200 bg-white p-6 text-violet-950 shadow-xl backdrop:bg-transparent"
	oncancel={() => resolve(false)}
>
	<h2 class="mb-4 text-xl font-bold">Confirmation</h2>
	<p class="mb-6 text-sm break-words">{text}</p>
	<div class="flex justify-end gap-2">
		<button
			type="button"
			class="bg-violet-100 text-violet-900 hover:bg-violet-200"
			onclick={() => resolve(false)}
		>
			Annuler
		</button>
		<button type="button" onclick={() => resolve(true)}>{confirmLabel}</button>
	</div>
</dialog>
