# Les noeuds du Blueprint

## Comment on organise les noeuds

Dans l'éditeur, l'utilisateur construit son programme en reliant des noeuds. On reprend le principe des Blueprints d'Unreal Engine avec deux sortes de fils. Les fils blancs indiquent dans quel ordre les actions s'exécutent. Les fils de données font passer une valeur d'un noeud à l'autre, par exemple le résultat d'une addition ou la condition d'un `IF`.

- Un événement comme `ON_START` démarre une partie du programme. Il a une sortie d'exécution. Certains événements ont aussi une sortie de données, par exemple la touche pour `ON_KEY_PRESSED` (la touche pressée ici).
- Une action comme `SET_CELL_COLOR` a une entrée d'exécution à gauche et une sortie à droite pour passer à la suite. Elle peut aussi recevoir ou produire des données.
- Un calcul comme `ADD` ou `MULTIPLY` a seulement des ports de données. Le résultat est utilisé quand un autre noeud en a besoin.
- Un `IF` a une entrée d'exécution et une condition. Il a deux sorties d'exécution, Vrai et Faux. Une boucle a une sortie pour son corps et une autre pour la suite. Un `RETURN` termine la fonction, donc il n'a pas de sortie d'exécution.

## Le catalogue partagé

Le fichier nodes.json contient la définition de chaque type de noeud. On y a mis le nom affiché, une petite description, la catégorie et la liste des ports. L'éditeur s'appuyera sur ce fichier pour dessiner les noeuds. Le serveur Java lira le même catalogue pour vérifier les liaisons avant de générer le code.

Un port a un identifiant `id` pour le retrouver dans les connexions et un `label` pour l'afficher dans l'éditeur. Pour un port de données, `type` utilise les valeurs de `VariableType.ts` (`string`, `number`, `boolean`, `array`, `list`), partagées avec le serveur Java. On laisse `null` quand le type dépend du noeud (ex GET_VARIABLE peut retourner n'importe quel type). Les ports d'exécution (ports où on peut brancher un fil) utilisent `kind: "BLOC"` et les ports de données (ex: ce qui sort de GET_VARIABLE) utilisent `kind: "DATA"`.

Par exemple, voilà la définition du `IF` :

```json
{
    "IF": {
        "label": "Si / Sinon",
        "description": "Choisit la branche à exécuter selon la condition.",
        "category": "CONTROL",
        "inputs": [
            { "id": "exec", "label": "Exécution", "kind": "BLOC" },
            { "id": "condition", "label": "Condition", "kind": "DATA", "type": "boolean" }
        ],
        "outputs": [
            { "id": "true", "label": "Vrai", "kind": "BLOC" },
            { "id": "false", "label": "Faux", "kind": "BLOC" }
        ]
    }
}
```

## Le JSON d'un projet

Le projet garde dans `noeuds` les blocs que l'utilisateur a placés, avec leur `id`, leur `type` et les valeurs saisies dans `params`. Chaque noeud garde ses fils d'exécution dans `children`. Les clés correspondent à ses ports de sortie. Pour chaque sortie, on indique la liste des entrées reliées avec l'id du noeud d'arrivée (`nodeid`) et celui de son entrée (`port`). On laisse `children` à `{}` quand aucun fil ne part du noeud.

Par exemple, pour savoir ce qu'on fait si la condition est vraie, on regarde directement `children.true` sur le `IF`. On y retrouve l'entrée `exec` du noeud `3`.

Pour les données, on regarde `source` dans `params`. On peut y mettre une valeur littérale comme `"true"` ou une référence comme `{"nodeid": "2", "port": "result"}`. Dans ce cas, on indique le noeud qui fournit la valeur et le nom de sa sortie.

Dans cet exemple, au démarrage, on compare `3` et `5`, puis on affiche un message selon le résultat :

```json
{
    "blueprint": {
        "noeuds": [
            {
                "id": "0",
                "type": "ON_START",
                "children": { "next": [{ "nodeid": "1", "port": "exec" }] }
            },
            {
                "id": "1",
                "type": "IF",
                "params": [{ "name": "condition", "type": "boolean", "source": { "nodeid": "2", "port": "result" } }],
                "children": {
                    "true": [{ "nodeid": "3", "port": "exec" }],
                    "false": [{ "nodeid": "4", "port": "exec" }]
                }
            },
            {
                "id": "2",
                "type": "LESS_THAN",
                "params": [
                    { "name": "left", "type": "number", "source": "3" },
                    { "name": "right", "type": "number", "source": "5" }
                ],
                "children": {}
            },
            {
                "id": "3",
                "type": "DISPLAY_VALUE",
                "params": [{ "name": "value", "type": "string", "source": "Plus petit" }],
                "children": {}
            },
            {
                "id": "4",
                "type": "DISPLAY_VALUE",
                "params": [{ "name": "value", "type": "string", "source": "Plus grand ou égal" }],
                "children": {}
            }
        ]
    }
}
```
