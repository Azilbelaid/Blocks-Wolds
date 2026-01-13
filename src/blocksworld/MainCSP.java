package blocksworld;

import java.util.*;
import modelling.*;
import cp.*;
import javax.swing.JFrame;
import bwmodel.*;
import bwui.*;

public class MainCSP {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Demande du nombre de blocs 
        int nb;
        while (true) {
            System.out.print("Nombre de blocs : ");
            nb = sc.nextInt();
            if (nb > 0) break;
            System.out.println("Veuillez entrer un nombre positif.");
        }

        // Demande du nombre de piles 
        int np;
        while (true) {
            System.out.print("Nombre de piles : ");
            np = sc.nextInt();
            if (np > 0) break;
            System.out.println("Veuillez entrer un nombre positif.");
        }

        BlockWorldConstraint monde = new BlockWorldConstraint(nb, np);
        Set<Constraint> constraintsBase = monde.getConstraints();
        RegularityConstraints reg = new RegularityConstraints(monde);
        CroissanteConstraints croiss = new CroissanteConstraints(monde);

        // Choix des contraintes 
        int choixContraintes;
        while (true) {
            System.out.println("\nChoix des contraintes :");
            System.out.println("1 - Configuration régulière");
            System.out.println("2 - Configuration croissante");
            System.out.println("3 - Régulière + croissante");
            System.out.print("Votre choix : ");
            choixContraintes = sc.nextInt();

            if (choixContraintes >= 1 && choixContraintes <= 3) break;
            System.out.println("Choix invalide, veuillez réessayer.");
        }

        Set<Constraint> contraintes = new HashSet<>();
        String titre;

        // Sélection des contraintes selon le choix de l'utilisateur
        switch (choixContraintes) {
            case 1:
                contraintes.addAll(reg.getContraintesRegulieres());
                contraintes.addAll(constraintsBase);
                titre = "Configuration régulière";
                break;
            case 2:
                contraintes.addAll(croiss.getContraintesCroissante());
                contraintes.addAll(constraintsBase);
                titre = "Configuration croissante";
                break;
            case 3:
                contraintes.addAll(reg.getContraintesRegulieres());
                contraintes.addAll(croiss.getContraintesCroissante());
                contraintes.addAll(constraintsBase);
                titre = "Configuration régulière et croissante";
                break;
            default:
                System.out.println("Choix de contraintes invalide.");
                sc.close();
                return;
        }

        // Choix du solveur 
        int choixSolver;
        while (true) {
            System.out.println("\nChoix du solveur :");
            System.out.println("1 - BacktrackSolver");
            System.out.println("2 - MACSolver");
            System.out.println("3 - HeuristicMACSolver");
            System.out.println("4 - Tous les solveurs");
            System.out.print("Votre choix : ");
            choixSolver = sc.nextInt();

            if (choixSolver >= 1 && choixSolver <= 4) break;
            System.out.println("Choix invalide, veuillez réessayer.");
        }

        sc.close();

        // Lancer les solveurs 
        lancerSolveurs(titre, monde, contraintes, nb, choixSolver);
    }

    // Méthode pour lancer les solveurs et afficher les résultats
    private static void lancerSolveurs(String titre, BlockWorldConstraint monde, Set<Constraint> contraintes,
                                       int nbBlocks, int choixSolver) {

        System.out.println("Test : " + titre);

        // Initialisation des variables et heuristiques
        Set<Variable> variables = monde.getVariables();
        VariableHeuristic varHeuristic = new NbConstraintsVariableHeuristic(contraintes, true);
        Random random = new Random();
        ValueHeuristic valHeuristic = new RandomValueHeuristic(random);

        // Liste de solveurs à utiliser selon le choix
        List<Solver> solveurs = new ArrayList<>();
        switch (choixSolver) {
            case 1:
                solveurs.add(new BacktrackSolver(variables, contraintes));
                break;
            case 2:
                solveurs.add(new MACSolver(variables, contraintes));
                break;
            case 3:
                solveurs.add(new HeuristicMACSolver(variables, contraintes, varHeuristic, valHeuristic));
                break;
            case 4:
                solveurs.add(new BacktrackSolver(variables, contraintes));
                solveurs.add(new MACSolver(variables, contraintes));
                solveurs.add(new HeuristicMACSolver(variables, contraintes, varHeuristic, valHeuristic));
                break;
            default:
                System.out.println("Choix de solveur invalide.");
                return; 
        }

        // Exécution de chaque solveur sélectionné
        for (Solver solver : solveurs) {

            System.out.println("\nSolver : " + solver.getClass().getSimpleName());

            long t0 = System.currentTimeMillis();
            Map<Variable, Object> solution = solver.solve();
            long t1 = System.currentTimeMillis();
            long temps = t1 - t0;

            System.out.println("Temps : " + temps + " ms");

            // Affichage de la solution si elle existe
            if (solution == null) {
                System.out.println("Aucune solution trouvée.");
            } else {
                System.out.println("Solution : " + solution);
                afficherEtat(solver, temps , solution, monde, nbBlocks);
            }
        }
        System.out.println("Exécution terminée.");
    }

    // Méthode pour afficher l'état du monde des blocs dans une fenêtre graphique
    private static void afficherEtat(Solver solver,long tempsExecution,
                                     Map<Variable, Object> affectation,BlockWorldConstraint monde,
                                     int nb) {

        // Création de l'état du monde
        BWStateBuilder<Integer> builder = BWStateBuilder.makeBuilder(nb);

        for (int b = 0; b < nb; b++) {
            Variable onB = monde.getVariablesON().get(b);
            int under = (int) affectation.get(onB);
            if (under >= 0) {
                builder.setOn(b, under);
            }
        }

        BWState<Integer> state = builder.getState();

        // Création du panel principal pour l'affichage
        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setLayout(new java.awt.BorderLayout());

        // Affichage du solver et du temps d'exécution
        javax.swing.JLabel info = new javax.swing.JLabel(
                "Solver : " + solver.getClass().getSimpleName()
                + "    |    Temps : " + tempsExecution + " ms",
                javax.swing.SwingConstants.CENTER
        );

        // Ajout du message avec le temps et du composant graphique du monde
        panel.add(info, java.awt.BorderLayout.NORTH);
        BWIntegerGUI gui = new BWIntegerGUI(nb);
        panel.add(gui.getComponent(state), java.awt.BorderLayout.CENTER);

        // Construction de la fenêtre
        JFrame frame = new JFrame(solver.getClass().getSimpleName());
        frame.add(panel);
        frame.pack();
        frame.setSize(400, 450);
        frame.setVisible(true);
    }
}
