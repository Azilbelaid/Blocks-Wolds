Blocks World - Aide à la Décision en IA
Ce projet a été réalisé dans le cadre de la Licence 3 Informatique à l'Université de Caen (UNICAEN) pour le module Aide à la Décision en Intelligence Artificielle. Il explore la modélisation, la planification, la résolution de contraintes (CSP) et le data mining à travers le problème classique du "Monde des Blocs".




📋 Présentation du Projet
Le Blocks World consiste à manipuler un ensemble de blocs pour passer d'une configuration initiale à une configuration finale en respectant des règles précises. Ce projet implémente plusieurs approches pour résoudre ce problème :


Modélisation : Représentation de l'état des blocs (variables on, fixed, free) et gestion de contraintes de structure (équilibre, ordre croissant, régularité).



Planification : Recherche d'une séquence d'actions optimale via différents algorithmes.


CSP (Constraint Satisfaction Problem) : Formulation du problème comme un ensemble de contraintes à satisfaire avec différents solveurs.



Extraction de connaissances : Utilisation de l'algorithme Apriori pour découvrir des motifs fréquents dans les configurations de blocs.

🛠️ Algorithmes Implémentés
Planification 


DFS (Depth-First Search)

BFS (Breadth-First Search)

Dijkstra

A* (avec heuristiques : nombre de blocs mal placés et différence de piles)

Solveurs CSP 

BacktrackSolver

MACSolver

HeuristicMACSolver

🚀 Installation et Exécution
Compilation
Placez-vous dans le répertoire /src et compilez le projet :

Bash

javac -d ../build -cp ../lib/blocksworld.jar:../lib/bwgenerator.jar */*.java


Exécution
Vous pouvez lancer les différents modules via les classes Main dédiées :

Modélisation : java -cp ../build:../lib/blocksworld.jar:../lib/bwgenerator.jar blocksworld.MainModelling

Planification : java -cp ../build:../lib/blocksworld.jar:../lib/bwgenerator.jar blocksworld.MainPlanning

CSP : java -cp ../build:../lib/blocksworld.jar:../lib/bwgenerator.jar blocksworld.MainCSP

Data Mining : java -cp ../build:../lib/blocksworld.jar:../lib/bwgenerator.jar blocksworld.MainDataMining



📝 Auteur

Belaid Azil - Étudiant en L3 Informatique
