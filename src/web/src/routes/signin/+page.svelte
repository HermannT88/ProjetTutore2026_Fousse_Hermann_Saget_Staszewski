<script lang="ts">
// TODO BD 
</script>

<div class="flex min-h-screen items-center justify-center bg-violet-50 px-4">
	<form class="w-full max-w-md rounded-2xl bg-white p-8 shadow-lg">
		<h1 class="mb-6 text-center text-3xl font-bold text-violet-950">
			Inscription
		</h1>

		<div class="mb-4">
			<label for="name" class="mb-2 block text-sm font-medium text-violet-900">
				Nom
			</label>
			<input
				type="text"
				id="name"
				name="name"
				required
				class="w-full rounded-lg border border-violet-200 px-3 py-2 focus:border-violet-500 focus:outline-none"
			/>
		</div>

		<div class="mb-4">
			<label for="email" class="mb-2 block text-sm font-medium text-violet-900">
				Email
			</label>
			<input
				type="email"
				id="email"
				name="email"
				required
				class="w-full rounded-lg border border-violet-200 px-3 py-2 focus:border-violet-500 focus:outline-none"
			/>
		</div>

		<div class="mb-6">
			<label for="password" class="mb-2 block text-sm font-medium text-violet-900">
				Mot de passe
			</label>
			<input
				type="password"
				id="password"
				name="password"
				required
				class="w-full rounded-lg border border-violet-200 px-3 py-2 focus:border-violet-500 focus:outline-none"
			/>
		</div>

		<button
			type="submit"
			class="w-full rounded-lg bg-violet-600 px-4 py-2 font-semibold text-white transition hover:bg-violet-700"
		>
			S'inscrire
		</button>

		<p class="mt-4 text-center text-sm text-gray-600">
			Déjà un compte ?
			<a href="/login" class="font-medium text-violet-600 hover:underline">
				Se connecter
			</a>
		</p>
	</form>
</div>