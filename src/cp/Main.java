package cp;

import java.util.*;
import modelling.*;

public class Main {
    public static void main(String[] args) {
        // Créer les variables avec leurs domains 
        Variable v1 = new Variable("v1", Set.of(1, 2, 3));
        Variable v2 = new Variable("v2", Set.of(1, 2, 3));
        Variable v3 = new Variable("v3", Set.of(1, 2, 3));
        Variable v4 = new Variable("v4", Set.of(1, 2));
        Variable v5 = new Variable("v5", Set.of(1, 2, 3));

        // Créer les contraintes 
        DifferenceConstraint diff1 = new DifferenceConstraint(v1, v2);
        DifferenceConstraint diff2 = new DifferenceConstraint(v2, v3);
        DifferenceConstraint diff3 = new DifferenceConstraint(v3, v4);
        Implication imp1 = new Implication(v1, Set.of(1, 2), v2, Set.of(2, 3));
        Implication imp2 = new Implication(v4, Set.of(1), v5, Set.of(3));
        Set<Object> ensemble1 = Set.of(2);
        UnaryConstraint unary1 = new UnaryConstraint(v1, ensemble1);

        // Créer l'ensemble des variables et constraints
        Set<Variable> setVar = new HashSet<>();
        setVar.add(v1);
        setVar.add(v2);
        setVar.add(v3);
        setVar.add(v4);
        setVar.add(v5);

        Set<Constraint> setContraint = new HashSet<>();
        setContraint.add(diff1);
        setContraint.add(diff2);
        setContraint.add(diff3);
        setContraint.add(imp1);
        setContraint.add(imp2);
        setContraint.add(unary1);

        //Créer les valeur pour l'heuristic 

        //VariableHeuristic peut étre (DomainSizeVariableHeuristic "selon le domain" || 
        // NbConstraintsVariableHeuristic "selon le nombre de contraintes impliquent la variable  ")
        
        //VariableHeuristic varHeuristic = new DomainSizeVariableHeuristic(true);
        VariableHeuristic varHeuristic = new NbConstraintsVariableHeuristic(setContraint, true);
        
        
        Random random = new Random();
        ValueHeuristic valeurHeuristic = new RandomValueHeuristic(random);


        // Choisire le Solver (Backtrack || MacSolver || HeuristicMacSolver)

        //Solver solver = new BacktrackSolver(setVar, setContraint);
        //Solver solver = new MACSolver(setVar, setContraint);
        Solver solver = new HeuristicMACSolver(setVar, setContraint, varHeuristic, valeurHeuristic);

        // Résoudre le probléme 
        Map<Variable, Object> resultat = solver.solve();
        
        // Afficher le résultat 
        if (resultat != null) {
            System.out.println("Solution trouver: ");
            for (Map.Entry<Variable, Object> entry : resultat.entrySet()) {
                System.out.println(entry.getKey().getName() + " = " + entry.getValue());
            }
        } else {
            System.out.println("Pas de solution.");
        }
    }
}
