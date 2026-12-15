import type { ProjectData } from '#lib/types/Project.svelte.ts';

// See https://svelte.dev/docs/kit/types#app.d.ts
// for information about these interfaces
declare global {
	namespace App {
		// interface Error {}
		// interface Locals {}
		interface PageData {
			project?: ProjectData;
		}
		// interface PageState {}
		// interface Platform {}
	}
}

export {};
