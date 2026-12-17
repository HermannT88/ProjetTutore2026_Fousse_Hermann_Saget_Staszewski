# Itération n°1

**Sujet :** Programmation visuelle d’environnements sur grille 2D  
**Groupe :** FOUSSE Emelyne - HERMANN Taino - SAGET Logan - STASZEWSKI Rayane  
**Tuteur :** Yannick Parmentier

## 1) Objectifs de l’itération

[1] Visuel simple de l’éditeur web et de la gestion des projets.  
[2] Interactions simples entre le serveur Java et l’application web (sauvegarde et récupération des projets).  
[3] Compilation et retranscription d’un code Java à partir d’un JSON.  
[4] Création d’une grille 2D et implémentation de la logique de la grille et de ses éléments.

## 2) Validation de l’itération

**Validation :** Depuis le navigateur, transmettre un graphe minimal, le compiler et lancer son traitement. Vérifier également le retour d’un JSON invalide et l’indisponibilité du service.

Enfin, vérifier le bon fonctionnement du lancement de la fenêtre JavaFX avec les bons paramètres.

## 3) Fonctionnalités implémentées

**Partie Java / serveur**

[1] Écriture et compilation d’un programme Java correct à partir d’un JSON (bloc conditionnel et affichage).  - Logan
[2] Lancement d’une fenêtre JavaFX avec les bons paramètres.  - Taïno
[3] Ajout d’éléments à la grille JavaFX.  - Taïno
[4] Lancement d’un serveur HTTP pour interagir avec le frontend.  - Logan
[5] Récupération et envoi des projets de l’utilisateur. - Logan
[6] Compilation et écriture d’un programme à partir du blueprint via l’interface web. - Logan

**Partie TypeScript / web**

[1] Accès à la page de gestion des projets et appel au serveur Java pour récupérer les projets de l’utilisateur.  - Rayane
[2] Interface de création de projet et de création de compte.  - Emelyne et Rayane
[3] Création concrète d’un projet et envoi des informations au serveur Java pour l’enregistrer pour l’utilisateur.  - Emelyne
[4] Interface de l’éditeur de blueprint. - Emelyne et Rayane
[5] Envoi des informations du blueprint prêt à être compilé au serveur. - Emelyne

## 4) Fonctionnalités à terminer

Aucune fonctionnalité ne reste à terminer. Nous avons décidé de nous limiter à ces fonctionnalités, puis de rédiger de nombreux tests afin de vérifier l’intégrité et la fiabilité des fonctionnalités déjà implémentées.