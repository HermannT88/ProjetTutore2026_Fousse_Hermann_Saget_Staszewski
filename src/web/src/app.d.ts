import type { Project } from '#lib/types/Project.ts';

// See https://svelte.dev/docs/kit/types#app.d.ts
// for information about these interfaces
declare global {
	namespace App {
		// interface Error {}
		// interface Locals {}
		interface PageData {
			project?: Project;
		}
		// interface PageState {}
		// interface Platform {}
	}
}

export {};
