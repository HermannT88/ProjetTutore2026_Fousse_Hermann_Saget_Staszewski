# Les noeuds qu'on compte implémenter

Dans l'ébauche du projet, on avait regroupé les opérations qu'on voulait pouvoir faire dans un Blueprint. Pour l'itération 1, on a repris cette liste pour voir à quoi chaque opération correspondrait dans l'éditeur.

Par exemple, pour les tableaux, on avait une seule ligne dans l'ébauche. Dans l'éditeur, on aura quatre noeuds pour créer un tableau, connaître sa taille, lire une case et modifier son contenu. À l'inverse, pour afficher un score ou un message, on utilisera le même noeud.

On a retenu 47 types de noeuds pour l'ensemble du projet. On les implémentera au fur et à mesure des itérations, en commençant par un premier programme qu'on pourra compiler et lancer depuis l'éditeur.

## Les noeuds qu'on a retenus

On reprend ici les identifiants du fichier nodes.json.

| Ce qu'on veut faire                                                                               | Noeuds prévus                                                                                    |
| ------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------ |
| Réagir au démarrage, à chaque mise à jour de la grille, à une touche ou à un clic sur une cellule | `ON_START`, `EVENT_ON_TICK`, `ON_KEY_PRESSED`, `ON_CELL_CLICKED`                                 |
| Choisir quelle suite d'instructions exécuter                                                      | `IF`, `SWITCH`                                                                                   |
| Répéter des instructions ou parcourir une collection                                              | `FOR`, `WHILE`, `FOR_EACH`                                                                       |
| Lire et modifier une variable                                                                     | `GET_VARIABLE`, `ASSIGN_VARIABLE`                                                                |
| Manipuler un tableau                                                                              | `GET_ARRAY_LENGTH`, `GET_ARRAY_ITEM`, `SET_ARRAY_ITEM`                           |
| Ajouter et retirer des éléments dans une liste                                                  | `ADD_LIST_ITEM`, `REMOVE_LIST_ITEM`                                               |
| Créer une instance et accéder à ses attributs                                 | `CREATE_INSTANCE`, `GET_ATTRIBUTE`, `SET_ATTRIBUTE`                                     |
| Définir une énumération et utiliser ses valeurs                                                   | `DEFINE_ENUM`, `ENUM_VALUE`                                                                      |
| Faire des calculs et tirer un nombre au hasard                                                    | `ADD`, `SUBTRACT`, `MULTIPLY`, `DIVIDE`, `MODULO`, `RANDOM_NUMBER`                               |
| Comparer deux valeurs                                                                             | `EQUAL`, `NOT_EQUAL`, `LESS_THAN`, `GREATER_THAN`, `LESS_THAN_OR_EQUAL`, `GREATER_THAN_OR_EQUAL` |
| Combiner ou inverser des conditions                                                               | `AND`, `OR`, `NOT`                                                                               |
| Appeler une fonction et en sortir avec ou sans valeur de retour                        | `CALL_FUNCTION`, `RETURN`                                                     |
| Regrouper deux coordonnées et accéder à une cellule                                               | `CREATE_COORDINATES`, `GET_CELL`                                                                 |
| Lire et modifier les propriétés d'une cellule                                                     | `GET_CELL_PROPERTY`, `SET_CELL_PROPERTY`                                                         |
| Déplacer un élément                                                                               | `MOVE_ELEMENT`                                                                                   |
| Changer la couleur ou l'image d'une cellule                                                       | `SET_CELL_COLOR`, `SET_CELL_IMAGE`                                                               |
| Choisir quel élément s'affiche au-dessus des autres                                               | `SET_ELEMENT_Z_INDEX`                                                                            |
| Afficher un message ou une valeur                                                                 | `DISPLAY_VALUE`                                                                                  |

## Ce qu'on fera sans noeud supplémentaire

Lors de l'ébauche, nous avions prévu d'autres noeuds, mais on s'est rendu compte qu'elles étaient soit inutiles, soit déjà couvertes par d'autres noeuds. Par exemple :

- Déclarer une variable (`DECLARE_VARIABLE`). On le fait déjà dans le panneau des variables de l'éditeur. On peut ensuite lire ou modifier sa valeur à plusieurs endroits du Blueprint.
- Créer un tableau ou une liste. On choisit le type `array` ou `list` dans la fenêtre de création de variable. On garde les noeuds qui servent à manipuler leurs éléments.
- Définir une fonction ou une classe. Les boutons de l'éditeur créent déjà un Blueprint pour chacune. On garde `CALL_FUNCTION` pour appeler une fonction et `CREATE_INSTANCE` pour créer un objet pendant l'exécution.
- Utiliser une constante (`CONSTANT`). Pour ajouter 1 au score, on pourra saisir directement 1 dans la deuxième entrée de l'addition et/ou ajouter une constante depuis l'éditeur.
- Afficher du texte (`DISPLAY_TEXT`). Dans l'exemple de la chasse au trésor, on utilisera `DISPLAY_VALUE` pour afficher "Trouvé !" ou "Mauvaise case".
- Lire et modifier l'état d'une cellule (`GET_CELL_STATE` et `SET_CELL_STATE`). Dans le Jeu de la vie, on pourra par exemple définir une propriété booléenne `vivante` et utiliser les deux noeuds qui servent déjà à lire et modifier une propriété. Du coup l'état d'une cellule devient une propriété comme une autre.
- Récupérer les cellules voisines (`GET_CELL_NEIGHBORS`). On pourra parcourir les cases autour de la cellule avec deux boucles et `GET_CELL`. Pour le Jeu de la vie, on ignorera la cellule du milieu et les coordonnées en dehors de la grille.
- Récupérer les paramètres d'une fonction (`GET_FUNCTION_PARAMETER`). On prévoit de les rendre disponibles directement dans le Blueprint de la fonction.
