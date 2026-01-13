package planning;

import java.util.*;
import modelling.Variable;

public class Main {
    public static void main(String[] args) {

        //Définir les variables 
        Variable x = new Variable("x", new HashSet<>(Arrays.asList(1, 2, 3)));
        Variable y = new Variable("y", new HashSet<>(Arrays.asList(1, 2, 3)));

        //Définir les états
        Map<Variable, Object> etatInitial = Map.of(x, 1, y, 2);
        Map<Variable, Object> goalState = Map.of(x, 2, y, 3);
        Goal goal = new BasicGoal(goalState);

        System.out.println("---Etats: ");
        System.out.println("Etat initial : " + etatInitial);
        System.out.println("But     : " + goalState);
        System.out.println();


        //Définir les actions
        Set<Action> actions = new HashSet<>();
        actions.add(new BasicAction(Map.of(x, 1), Map.of(x, 2), 1));
        actions.add(new BasicAction(Map.of(x, 2), Map.of(x, 3), 1));
        actions.add(new BasicAction(Map.of(y, 1), Map.of(y, 2), 1));
        actions.add(new BasicAction(Map.of(y, 2), Map.of(y, 3), 1));

        //Créer les planificateurs
        DFSPlanner dfsPlanner = new DFSPlanner(etatInitial, actions, goal);
        BFSPlanner bfsPlanner = new BFSPlanner(etatInitial, actions, goal);
        DijkstraPlanner dijkstraPlanner = new DijkstraPlanner(etatInitial, actions, goal);
        Heuristic heuristic = new DefautHeuristic();
        AStarPlanner astarPlanner = new AStarPlanner(etatInitial, actions, goal, heuristic);

        //Activer le comptage
        dfsPlanner.activateNodeCount(true);
        bfsPlanner.activateNodeCount(true);
        dijkstraPlanner.activateNodeCount(true);
        astarPlanner.activateNodeCount(true);

        //Exécuter chaque planificateur
        List<Action> planDFS = dfsPlanner.plan();
        System.out.println("DFS → Nœuds explorés : " + dfsPlanner.getCountnoeudsExplores());
        if (planDFS == null) {
            System.out.println("Aucun plan trouvé");
        } else {
            System.out.println("Plan trouvé (" + planDFS.size() + " actions) :");
            for (int i = 0; i < planDFS.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + planDFS.get(i));
            }
        }


        List<Action> planBFS = bfsPlanner.plan();
        System.out.println("\nBFS → Nœuds explorés : " + bfsPlanner.getCountnoeudsExplores());
        if (planBFS == null) {
            System.out.println("Aucun plan trouvé");
        } else {
            System.out.println("Plan trouvé (" + planBFS.size() + " actions) :");
            for (int i = 0; i < planBFS.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + planBFS.get(i));
            }
        }


        List<Action> planDijkstra = dijkstraPlanner.plan();
        System.out.println("\nDijkstra → Nœuds explorés : " + dijkstraPlanner.getCountnoeudsExplores());
        if (planDijkstra == null) {
            System.out.println("Aucun plan trouvé");
        } else {
            System.out.println("Plan trouvé (" + planDijkstra.size() + " actions) :");
            for (int i = 0; i < planDijkstra.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + planDijkstra.get(i));
            }
        }


        List<Action> planAStar = astarPlanner.plan();
        System.out.println("\nAstra → Nœuds explorés : " + astarPlanner.getCountnoeudsExplores());
        if (planAStar == null) {
            System.out.println("Aucun plan trouvé");
        } else {
            System.out.println("Plan trouvé (" + planAStar.size() + " actions) :");
            for (int i = 0; i < planAStar.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + planAStar.get(i));
            }
        }
    }
}
