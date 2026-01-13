package cp;

import java.util.*;
import modelling.*;

public class HeuristicMACSolver extends AbstractSolver {
    private VariableHeuristic variableHeuristic; // Heuristique pour les variables
    private ValueHeuristic valueHeuristic; // Heuristique pour les valeurs
    
    public HeuristicMACSolver(Set<Variable> variables, Set<Constraint> contraintes, VariableHeuristic variableHeuristic, ValueHeuristic valueHeuristic){
        super(variables, contraintes);

        this.variableHeuristic = variableHeuristic; // Assigner l'heuristique des variables
        this.valueHeuristic = valueHeuristic; // Assigner l'heuristique des valeurs
    }

    @Override
    public Map<Variable, Object> solve() {
        Map<Variable, Set<Object>> domaines = new HashMap<>();
        for (Variable bestVar : super.variables) {
            Set<Object> domain = new HashSet<>(bestVar.getDomain());
            domaines.put(bestVar, domain);// recuperer dans le map chaque variable avec son domaine
        }

        // on appelle mac avec assignement vide,liste des variable ,
        Map<Variable,Object> affectation =new HashMap<>();
        LinkedList<Variable> variablesNonAssigner = new LinkedList<>(variables);
        return mac(affectation, variablesNonAssigner, domaines);
    }

    private Map<Variable, Object> mac(Map<Variable, Object> affectation, LinkedList<Variable> variablesNonAssigner, Map<Variable, Set<Object>> domaines) {
        // si toutes les variables ont ete assignees
        if (variablesNonAssigner.isEmpty()) {
            return affectation;
        }
        // ceer une instance de ArcConsistency pour reduction des domaines par AC1
        ArcConsistency ac = new ArcConsistency(contraintes);
        if (!ac.ac1(domaines)) {
            return null; // y a au moins un domaine vide donc pas de solution possible
        }

        // retirer une variable dans la liste variablesNonAssigner selon une heuristic (NbConstraintsVariableHeuristic || DomainSizeVariableHeuristic)
        //selon l'instance de VariableHeuristic
        Set<Variable> setVar = new HashSet<>(variablesNonAssigner);
        Variable bestVar = variableHeuristic.best(setVar,domaines);

        //retirer la variable de la liste variableNonAssigner 
        variablesNonAssigner.remove(bestVar);

        List domainRand = valueHeuristic.ordering(bestVar,domaines.get(bestVar));
        // on assigne des valeur au variable non assignees
        for (Object valeur : domainRand) {
            affectation.put(bestVar, valeur);

            // verifie si l'assignation partielle satisfait les contrainte ou pas 
            if (isConsistent(affectation)) {
                // appelle recursive pour assigner les autre variable
                Map<Variable, Object> result = mac(affectation, variablesNonAssigner, domaines);
                if (result != null) {
                    return result; // Solution trouvée
                }
            }
            
            // si la valeur actuelle ne satisfait pas les contraintes on l'annulle
            affectation.remove(bestVar);
        }

        // on remet bestVar dans la liste des variables non assignées on fait le backtrack
        variablesNonAssigner.addFirst(bestVar);

        return null; // aucune solution n'a ete trouve pour bestVar
    }


}