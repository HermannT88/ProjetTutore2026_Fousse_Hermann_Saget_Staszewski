# Projet tutoré 2026-27

## Programmation visuelle d’environnements sur grille 2D

### FOUSSE Emelyne - HERMANN Taïno - SAGET Logan - STASZEWSKI Rayane

---

### Objectif de l'application

Notre projet a pour objectif de permettre aux novices de l'informatique de pouvoir programmer leurs propres applications 2D. Pour cela, notre logiciel propose un système de programmation ludique et visuel qui s'inspire notamment des *Blueprints* d'*Unreal Engine 5*. Le concept est simple, toutes les instructions classiques des langages de programmation sont remplacées par des blocs à organiser et relier entre eux pour faire un programme. L'application proposera aussi des fonctions natives pour interagir directement avec la grille 2D. Enfin, la page *Workshop* du logiciel permettra aux utilisateurs de partager leurs créations.

### Architecture

Le logiciel est construit en deux parties, l'interface web et le serveur Java :

1. *Interface Web* :

**HTML, Tailwind CSS, TypeScript, Svelte**

L'interface web est le logiciel avec lequel l'utilisateur interagit. C'est depuis cette interface que les projets sont répertoriés et les Blueprints sont assemblés pour créer les jeux. C'est également dans cette partie que le workshop est implémenté.

2. *Serveur Java* :

**Java, JavaFX**

C'est la partie cachée de l'application qui va s'occuper de traduire les Blueprints en code Java exécutable et qui va ensuite afficher la fenêtre du jeu à l'exécution.



