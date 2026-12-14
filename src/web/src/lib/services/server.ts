import { toast } from 'svelte-sonner';

/**
 * Classe Serveur 
 * Permet de faire la liaison entre le serveur Java et l'application web 
 */
class Server {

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

            return await response.json();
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

			return await response.json();
		} catch (error) {
			toast.error("Impossible de contacter le serveur.");
			return null;
		}
    }
}