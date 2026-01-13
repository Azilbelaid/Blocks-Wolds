package blocksworld;

import java.util.*;
import modelling.*;
import planning.*;
import javax.swing.JFrame;
import bwmodel.*;
import bwui.*;

public class MainPlanning {

    private static BWState<Integer> makeBWState(Map<Variable, Object> instanciation,
                                               ActionBlocsWorld monde) {
        int n = monde.getVariablesON().size(); 
        BWStateBuilder<Integer> builder = BWStateBuilder.makeBuilder(n);

        for (int b = 0; b < n; b++) {
            Variable onB = monde.getVariablesON().get(b); 
            Object val = instanciation.get(onB);
            if (val != null) {
                int under = (int) val;
                if (under >= 0) { 
                    builder.setOn(b, under);
                }
            }
        }
        return builder.getState();
    }

    public static void main(String[] args) {
        int nb = 5;
        int np = 3;
        ActionBlocsWorld monde = new ActionBlocsWorld(nb, np);

        Set<Action> actions = monde.getActions();
        int sum = 0;
        for (Action act : actions) {
            System.out.println(act.toString());
            sum++;
        }
        System.out.println("Nombre d'actions : " + sum);

        Map<Variable, Object> etat_initial = new HashMap<>();
        etat_initial.put(monde.getVariablesON().get(0), -1);
        etat_initial.put(monde.getVariablesON().get(1), 3);
        etat_initial.put(monde.getVariablesON().get(2), 1);
        etat_initial.put(monde.getVariablesON().get(3), 0);
        etat_initial.put(monde.getVariablesON().get(4), -2);

        etat_initial.put(monde.getVariablesFixedB().get(0), true);
        etat_initial.put(monde.getVariablesFixedB().get(1), true);
        etat_initial.put(monde.getVariablesFixedB().get(2), false);
        etat_initial.put(monde.getVariablesFixedB().get(3), true);
        etat_initial.put(monde.getVariablesFixedB().get(4), false);

        etat_initial.put(monde.getVariablesFreeP().get(0), false);
        etat_initial.put(monde.getVariablesFreeP().get(1), false);
        etat_initial.put(monde.getVariablesFreeP().get(2), true);

        // Etat but
        Map<Variable, Object> etat_but = new HashMap<>();
        etat_but.put(monde.getVariablesON().get(0), -3);
        etat_but.put(monde.getVariablesON().get(1), 0);
        etat_but.put(monde.getVariablesON().get(2), 1);
        etat_but.put(monde.getVariablesON().get(3), 2);
        etat_but.put(monde.getVariablesON().get(4), 3);

        etat_but.put(monde.getVariablesFixedB().get(0), true);
        etat_but.put(monde.getVariablesFixedB().get(1), true);
        etat_but.put(monde.getVariablesFixedB().get(2), true);
        etat_but.put(monde.getVariablesFixedB().get(3), true);
        etat_but.put(monde.getVariablesFixedB().get(4), false);

        etat_but.put(monde.getVariablesFreeP().get(0), true);
        etat_but.put(monde.getVariablesFreeP().get(1), true);
        etat_but.put(monde.getVariablesFreeP().get(2), false);

        BasicGoal goal = new BasicGoal(etat_but);

        Heuristic heuristicBlock = new HueristicIsplacedBlocks(goal);
        Heuristic heuristicPile = new HeuristicWrongPile(goal);

        DFSPlanner dFSPlanner = new DFSPlanner(etat_initial, actions, goal);
        BFSPlanner bFSPlanner = new BFSPlanner(etat_initial, actions, goal);
        DijkstraPlanner dijkstraPlanner = new DijkstraPlanner(etat_initial, actions, goal);
        AStarPlanner astarPlanner = new AStarPlanner(etat_initial, actions, goal, heuristicPile);

        // Activer le comptage
        dFSPlanner.activateNodeCount(true);
        bFSPlanner.activateNodeCount(true);
        dijkstraPlanner.activateNodeCount(true);
        astarPlanner.activateNodeCount(true);

        // Liste des planificateurs
        List<Planner> planerList = new ArrayList<>();
        planerList.add(dFSPlanner);
        planerList.add(bFSPlanner);
        planerList.add(dijkstraPlanner);
        planerList.add(astarPlanner);

        // Exécuter tous les planificateurs
        Map<String, List<Action>> allPlans = new HashMap<>();

        for (Planner planner : planerList) {
            long debut = System.currentTimeMillis();
            List<Action> plan = planner.plan();
            long fin = System.currentTimeMillis();
            float temps = (fin - debut);

            System.out.println("\n====================");
            System.out.println("Planificateur : " + planner.getClass().getSimpleName());
            System.out.println("====================");

            System.out.printf("Temps d'exécution : %.2f ms\n", temps);
            System.out.println("Nombre d'actions du plan : " + (plan != null ? plan.size() : 0));

            if (plan != null && !plan.isEmpty()) {
                allPlans.put(planner.getClass().getSimpleName(), plan);
                System.out.println("Plan trouvé : ");
                for (int i = 0; i < plan.size(); i++) {
                    Action action = plan.get(i);
                    if (action instanceof BasicAction) {
                        BasicAction basicAction = (BasicAction) action;
                        System.out.println("  Action " + (i + 1) + " :");
                        System.out.println("    Préconditions : " + basicAction.getPrecondition());
                        System.out.println("    Effets : " + basicAction.getEffet());
                        System.out.println("    Coût : " + basicAction.getCost());
                    } else {
                        System.out.println("  Action " + (i + 1) + " : (Action inconnue)");
                    }
                }
            } else {
                System.out.println("Aucun plan trouvé.");
            }
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("\nChoisissez un plan à afficher (entrez le numéro correspondant) :");

        System.out.println("1 - DFSPlanner");
        System.out.println("2 - BFSPlanner");
        System.out.println("3 - DijkstraPlanner");
        System.out.println("4 - AStarPlanner");

        int choix = -1;
        while (choix < 1 || choix > 4) {
            System.out.print("Veuillez entrer un numéro valide (1 à 4): ");
            choix = scanner.nextInt();
        }

        // Récupérer le plan du planificateur choisi
        String selectedPlanName = "";
        switch (choix) {
            case 1:
                selectedPlanName = "DFSPlanner";
                break;
            case 2:
                selectedPlanName = "BFSPlanner";
                break;
            case 3:
                selectedPlanName = "DijkstraPlanner";
                break;
            case 4:
                selectedPlanName = "AStarPlanner";
                break;
        }

        List<Action> selectedPlan = allPlans.get(selectedPlanName);

        // Affichage du plan dans la fenêtre graphique
        int n = monde.getVariablesON().size();
        BWIntegerGUI gui = new BWIntegerGUI(n);
        JFrame frame = new JFrame("Planning");

        Map<Variable, Object> state = new HashMap<>(etat_initial);
        BWState<Integer> bwState = makeBWState(state, monde);
        BWComponent<Integer> component = gui.getComponent(bwState);

        frame.add(component);
        frame.pack();
        frame.setSize(600, 600);
        frame.setVisible(true);

        if (selectedPlan != null && !selectedPlan.isEmpty()) {
            for (Action a : selectedPlan) {
                try {
                    Thread.sleep(1_000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                state = a.successor(state);
                component.setState(makeBWState(state, monde));
            }
            System.out.println("Simulation du plan : terminée.");
        } else {
            System.out.println("Aucun plan à simuler.");
        }

        scanner.close();
    }
}
