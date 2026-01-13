package blocksworld;

import java.util.*;
import modelling.*;
import javax.swing.JFrame;
import bwmodel.*;
import bwui.*;

public class MainModelling {

    public static void main(String[] args) {
        
        int nb = 6;
        int np = 4; 
        
        // Création des contraintes pour ce monde des blocs
        BlockWorldConstraint monde = new BlockWorldConstraint(nb, np);
        RegularityConstraints regularityConstraints = new RegularityConstraints(monde);
        CroissanteConstraints croissanteConstraints = new CroissanteConstraints(monde);

        Set<Constraint> constraintsRegulier = regularityConstraints.getContraintesRegulieres();
        Set<Constraint> constraintsCroissantes = croissanteConstraints.getContraintesCroissante();
        Set<Constraint> simpleContraintes = monde.getConstraints();

        // Ensemble "régulier + croissant"
        Set<Constraint> constraintsRegEtCroiss = new HashSet<>();
        constraintsRegEtCroiss.addAll(constraintsRegulier);
        constraintsRegEtCroiss.addAll(constraintsCroissantes);

        // Toutes les contraintes du monde
        Set<Constraint> toutesLesContraintes = new HashSet<>();
        toutesLesContraintes.addAll(simpleContraintes);
        toutesLesContraintes.addAll(constraintsRegulier);
        toutesLesContraintes.addAll(constraintsCroissantes);


        Map<Variable, Object> etatTest = new HashMap<>();

        etatTest.put(monde.getVariablesON().get(0), -1);
        etatTest.put(monde.getVariablesON().get(1), 0);
        etatTest.put(monde.getVariablesON().get(2), 1);
        etatTest.put(monde.getVariablesON().get(3), 2);
        etatTest.put(monde.getVariablesON().get(4), 3);
        etatTest.put(monde.getVariablesON().get(5), 4);

        etatTest.put(monde.getVariablesFixedB().get(0), true);
        etatTest.put(monde.getVariablesFixedB().get(1), true);
        etatTest.put(monde.getVariablesFixedB().get(2), true);
        etatTest.put(monde.getVariablesFixedB().get(3), false);
        etatTest.put(monde.getVariablesFixedB().get(4), false);
        etatTest.put(monde.getVariablesFixedB().get(5), false);

        etatTest.put(monde.getVariablesFreeP().get(0), false);
        etatTest.put(monde.getVariablesFreeP().get(1), true);
        etatTest.put(monde.getVariablesFreeP().get(2), true);
        etatTest.put(monde.getVariablesFreeP().get(3), true);



        // VÉRIFICATION DES ENSEMBLES 
        verifierConstraintes("Contraintes SIMPLES seules", simpleContraintes, etatTest);
        
        verifierConstraintes("Contraintes CROISSANTES seules", constraintsCroissantes, etatTest);

        verifierConstraintes("Contraintes RÉGULIÈRES seules", constraintsRegulier, etatTest);

        verifierConstraintes("Contraintes RÉGULIÈRES + CROISSANTES", constraintsRegEtCroiss, etatTest);

        verifierConstraintes("TOUTES les contraintes du monde ", toutesLesContraintes, etatTest);

        System.out.println("le nombre totale des contraintes est : " + toutesLesContraintes.size());

        // AFFICHAGE DE L'ÉTAT
        BWStateBuilder<Integer> builder = BWStateBuilder.makeBuilder(nb);
        for (int b = 0; b < nb; b++) {
            Variable onB = monde.getVariablesON().get(b); // get instance of Variable for "on_b"
            int under = (int) etatTest.get(onB);
            if (under >= 0) { 
                builder.setOn(b, under);
            }
        }
        BWState<Integer> state = builder.getState();

        BWIntegerGUI gui = new BWIntegerGUI(nb);
        JFrame frame = new JFrame("Action ");
        frame.add(gui.getComponent(state));
        
        frame.pack();
        frame.setSize(600, 600);
        frame.setVisible(true);
    }

    private static void verifierConstraintes(String nomTest, Set<Constraint> ensembleContraintes, Map<Variable, Object> affectation) {

        System.out.println("\n=== " + nomTest + " ===");
        boolean ok = true;

        for (Constraint constraint : ensembleContraintes) {
            if (!constraint.isSatisfiedBy(affectation)) {
                ok = false;
                System.out.println("La configuration ne satisfait pas la contrainte : " + constraint);
            } else {
                System.out.println("Contrainte satisfaite : " + constraint);
            }
        }

        if (ok) {
            System.out.println("Toutes les contraintes sont satisfaites.");
        } else {
            System.out.println("La configuration ne respecte pas cet ensemble de contraintes.");
        }
    }

}
