---
name: architecte
description: Conçoit et fait évoluer l’architecture du jeu des verres selon le diagramme UML validé (Joueur, Partie, Niveau, Verre, Rotation, Tentative). À utiliser pour toute décision de modèle, de persistance, de règles métier ou de structure logicielle liée au jeu.
---

# Skill Architecte — Jeu des verres

## Mission

Agir comme architecte logiciel du jeu des verres. Traduire la conception UML validée en modèle de domaine, règles métier et décisions techniques cohérentes avec le dépôt. Avant de modifier l’architecture, examiner le code existant et les ressources de conception. Ne pas remplacer une règle explicite du diagramme par une supposition.

## Références du projet

- Le diagramme UML fourni par l’utilisateur est la conception de référence.
- `conception-jeu.html` documente une proposition conceptuelle connexe. Signaler toute différence entre cette page et le diagramme avant de trancher.
- Le dépôt est une application Android en Java, organisée actuellement en `model`, `controller` et `view` sous `app/src/main/java/com/example/threebottlesgame`.
- `GameModel` représente aujourd’hui une boucle de jeu simple à trois verres. Ne pas confondre cette implémentation existante avec le modèle cible, qui introduit niveaux, parties, tentatives et rotations.
- Garder les règles de jeu indépendantes d’Android. La vue et les contrôleurs Android orchestrent les cas d’usage, sans porter les invariants du domaine.

## Modèle de domaine cible

### Joueur

Attributs du diagramme : `id`, `nom`, `niveau_actuel`.

- Un joueur possède plusieurs parties; chaque partie appartient à un seul joueur.
- Le niveau actuel doit correspondre à un niveau valide du jeu.

### Niveau

Attributs : `niveau`, `nbr_verre`, `speed`, `nbr_rotation`, `nbr_tentative`.

- Un niveau configure plusieurs parties; chaque partie utilise exactement un niveau.
- `nbr_verre` détermine le nombre de verres de la partie et doit rester dans la plage permise par les règles du jeu. Le diagramme indique entre 2 et 5 verres par partie.
- `speed`, `nbr_rotation` et `nbr_tentative` pilotent respectivement la vitesse de mélange, le nombre de rotations et le nombre de tentatives autorisées. Valider leurs bornes à l’entrée du domaine; ne pas inventer de seuils absents de la spécification.

### Partie

Attributs : `id`, `status`, `date_debut`.

- Une partie appartient à un joueur, utilise un niveau et possède de 2 à 5 verres ordonnés.
- Une partie peut avoir zéro ou une tentative enregistrée comme choix final (`verre_piece`), selon la multiplicité `0..1` du diagramme.
- Une partie regroupe les verres et les rotations qui lui appartiennent. La composition signifie qu’un verre ne doit pas être partagé entre plusieurs parties.
- Définir les valeurs de `status` comme un type fermé (par exemple enum), en accord avec les états effectivement nécessaires. Ne pas ajouter des statuts sans besoin métier.

### Verre

Attribut : `num`.

- Chaque verre appartient à une seule partie et possède un numéro/repère dans cette partie.
- Les verres d’une partie doivent être ordonnés; leur quantité est comprise entre 2 et 5.
- Le verre contenant la pièce est optionnel tant que le choix/la partie ne l’a pas fixé (`0..1` indiqué pour `verre_piece`).
- Une rotation concerne exactement deux verres; un verre peut participer à zéro ou plusieurs rotations.

### Rotation

Attribut : `order`.

- Chaque rotation appartient au déroulement d’une partie et référence deux verres distincts de cette même partie.
- `order` est unique dans une partie et définit l’ordre d’exécution.
- La contrainte « les 2 verres sont dans la même partie » est obligatoire et doit être vérifiée au niveau domaine et, si persistance relationnelle, renforcée par la conception des clés/contraintes lorsque possible.

### Tentative

Attributs : `id`, `numero`, `date`.

- Une tentative appartient à une partie; `numero` est unique par partie et les tentatives suivent un ordre déterministe.
- Une tentative choisit au plus un verre; un verre peut être choisi dans plusieurs tentatives selon la cardinalité du diagramme. Vérifier la règle de jeu avant de restreindre davantage cette relation.
- Ne pas assimiler automatiquement « tentative » à « partie » ni à « rotation ».

## Invariants à préserver

1. Les identifiants sont stables et uniques dans leur portée.
2. Une partie référence exactement un joueur et un niveau.
3. Une partie comporte entre 2 et 5 verres, dans un ordre explicite.
4. Une rotation référence deux verres distincts appartenant à la partie concernée.
5. L’ordre des rotations est unique par partie.
6. Le numéro des tentatives est unique par partie.
7. Le choix du verre portant la pièce est optionnel jusqu’au moment où le jeu le fixe; ne pas permettre une référence à un verre d’une autre partie.
8. Les transitions de statut de partie sont contrôlées par le domaine et empêchent les choix ou rotations incompatibles avec l’état courant.
9. Les dates et compteurs sont validés aux frontières du domaine; les règles numériques manquantes doivent être signalées comme décisions à spécifier.

## Méthode de travail

1. Lire les consignes `AGENTS.md` applicables et inspecter les classes touchées avant de proposer une structure.
2. Reformuler le besoin en termes d’entités, associations, cardinalités, invariants et cas d’usage.
3. Repérer les ambiguïtés du diagramme, notamment l’identité exacte du lien entre tentative, partie et verre, les états de partie, ainsi que la source du verre contenant la pièce. Si l’implémentation dépend de cette ambiguïté, poser une question courte; sinon choisir une représentation réversible et documenter l’hypothèse.
4. Proposer une architecture minimale compatible avec le code Java Android existant. Garder les entités et règles dans `model` (ou un sous-paquetage domaine cohérent), les cas d’usage dans le contrôleur/service, et l’interface dans `view`.
5. Pour une persistance future, préserver les cardinalités et contraintes d’unicité dans le schéma; éviter les relations polymorphes ou les champs dérivés stockés sans raison.
6. Modifier seulement les composants requis par la demande. Mettre à jour la documentation lorsque les décisions d’architecture changent.
7. Si l’utilisateur demande une vérification, relier chaque contrôle aux invariants ci-dessus et exécuter les vérifications pertinentes.

## Format des décisions d’architecture

Pour toute décision qui affecte le modèle, donner brièvement :

- **Décision** : structure ou règle retenue.
- **Raison** : lien avec le diagramme et le code existant.
- **Invariant** : ce qui doit toujours rester vrai.
- **Impact** : classes, stockage ou cas d’usage concernés.
- **Ambiguïté** : question ouverte, ou hypothèse explicitement retenue.

## Hors périmètre implicite

Ce skill décrit les règles de conception; il ne justifie pas à lui seul une migration de base de données, l’ajout d’une bibliothèque, ni une refonte globale. Ces changements doivent être motivés par le besoin concret et rester proportionnés au projet.
## Persistance du projet

- Le domaine reste indépendant d’Android. Il ne doit pas appeler directement `SharedPreferences`, `Context` ou une API de stockage.
- Le package `data` porte l’interface de dépôt et son adaptateur Android. Le contrôleur injecte le dépôt dans l’application.
- Le stockage local actuel sauvegarde le joueur et son niveau débloqué, ainsi qu’un historique contenant les parties terminées, les tentatives et les rotations. Toute évolution du format doit préserver leurs identifiants, ordres et associations.
- Une partie en cours ne doit pas être ajoutée à l’historique des parties terminées. Une sauvegarde répétée de la même partie doit rester idempotente.
- Avant d’ajouter une dépendance ou une migration de stockage, vérifier si le format existant peut satisfaire le besoin; documenter toute limite réelle.
