Ce dépôt contient le code source de mon projet de jeu d'aventure textuel, réalisé dans le cadre du module IPO (Algorithmique et Programmation Orientée Objet) à l'ESIEE Paris.

## Fonctionnalités du Gameplay
Le jeu intègre de nombreuses mécaniques développées au fil des exercices du cours :

* **Exploration** : Navigation fluide entre différentes pièces (Nord, Sud, Est, Ouest, Haut, Bas).
* **Système d'Inventaire** : Gestion d'objets (Items) avec un poids limite pour le joueur (gestion de charge).
* **Mécaniques spéciales** :
    * **Beamer** : Un dispositif de téléportation mémorisant un lieu.
    * **Transporter Room** : Une pièce qui déplace le joueur aléatoirement.
    * **Portes verrouillées** : Nécessite de trouver la bonne clé/objet.
* **Historique** : Commande `back` pour revenir sur ses pas (gestion de Stack).
* **Commandes flexibles** : Système d'analyse syntaxique robuste.

## Compétences Techniques
Ce projet a permis de mettre en application les concepts suivants :

* **Architecture logicielle** : Séparation des responsabilités, couplage faible et cohésion forte.
* **Java Avancé** :
    * Utilisation des `Enum` pour la gestion des commandes et directions.
    * Collections (`HashMap`, `ArrayList`, `Stack`) pour la gestion des sorties et de l'inventaire.
    * Polymorphisme et Héritage.
* **Qualité du code** : Suppression de la duplication de code, Javadoc complète, et tests unitaires.

### Prérequis
* Java JDK 11 ou supérieur.
* BlueJ.
