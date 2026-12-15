Ce fichier est lu par Codex à chaque fois que l'on fait une PR afin de repérer les éventuelles problèmes dans notre code.
Il expose le contexte du projet afin qu'il puisse plus facilement nous aider à corriger les problèmes et repérer les oublies.

## Projet

Ce projet tutoré de BUT Informatique développe un outil de programmation visuelle pour créer des jeux et des simulations sur une grille 2D. Dans le navigateur, l'utilisateur assemble des noeuds et relie leurs ports pour définir le comportement de son programme. Il peut ensuite le compiler et le lancer dans une fenêtre JavaFX indépendante.

## Architecture

- `src/web/` contient l'application SvelteKit et TypeScript, dont l'accueil et l'éditeur Blueprint. Elle transmet le Blueprint en JSON au service Java local par HTTP et présente le résultat ou l'erreur à l'utilisateur.
- `src/server/` contient le service Java local, le compilateur et les classes du moteur. Le compilateur valide le graphe, construit un arbre Composite, génère du code source Java, puis le compile en fichiers `.class`. Le programme généré utilise les classes partagées du moteur pour s'exécuter et afficher la grille avec JavaFX.
- Un Blueprint décrit des noeuds et leurs liaisons. Une liaison identifie les deux noeuds et leurs ports. Les liaisons d'exécution indiquent l'ordre des actions et les liaisons de données déterminent les valeurs utilisées.

Le [README](README.md) présente le projet. L'[étude préalable](documents/iteration-1/etude-prealable/etude_prealable.pdf) détaille les cas d'utilisation, la conception et le planning.

## Revue des pull requests

Lis la description de la PR, le diff et les fichiers directement concernés. Vérifie les composants touchés et les appels réels.

Vérifie les points suivants :

- **Échanges web/Java.** Toutes les données échangées entre le front et le back doivent être cohérentes avec les types attendus. Les erreurs de parsing ou de sérialisation doivent être signalées.
- **Compilation.** Vérifie que le compilateur ne génère pas d'erreurs et que le code généré est correct. Vérifie les cas limites et les erreurs de logique.
- **Moteur 2D.** Vérifie que le moteur fonctionne correctement avec les nouveaux noeuds et liaisons. Vérifie les erreurs de logique et les comportements inattendus.

Signale en priorité les régressions et les erreurs concrètes introduites par la PR. Pour chaque point, indique la ligne concernée, la situation qui déclenche le problème et son effet.
