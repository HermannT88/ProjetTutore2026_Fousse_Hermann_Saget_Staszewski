import { toast } from 'svelte-sonner';

export interface ApiResponse{
    message: string, 
    error: boolean,
    content: any
}

/**
 * Classe Serveur 
 * Permet de faire la liaison entre le serveur Java et l'application web 
 */
export class Api {


    /**
     * Méthode de récupération des données 
     * @param endpoint 
     * @returns 
     */
    async getData(endpoint: string) {
        try {
            const response = await fetch(`http://localhost:5457/${endpoint}`);

            if(!response.ok){
                toast.error("La requête a échoué.");
                return null;
            }

            const result = await response.json() as ApiResponse;

            if(result.error == true) {
                toast.error(result.message)
                return null;
            } else {
                return result;
            }
        } catch(error){
            toast.error("Impossible de contacter le serveur.");
            return null;
        }
    }

    /**
     * Méthode d'envoi des données 
     * @param endpoint 
     * @param data 
     * @returns 
     */
    async postData(endpoint: string, data: any) {
        try {
            const response = await fetch(`http://localhost:5457/${endpoint}`, {
				method: 'POST',
				headers: {
					'Content-Type': 'application/json'
				},
				body: JSON.stringify(data)
			});

			if (!response.ok) {
				toast.error("La requête a échoué.");
				return null;
			}

            const result = await response.json() as ApiResponse;

			 if(result.error == true) {
                toast.error(result.message)
                return null;
            } else {
                return result;
            }
		} catch (error) {
			toast.error("Impossible de contacter le serveur.");
			return null;
		}
    }

    // pour endpoint projects
    getProjects() {
		return this.getData('projects');
	}

    createProject(name: string) {
		return this.postData('projects', { name });
	}
}

export const api = new Api();