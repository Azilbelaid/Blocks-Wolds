package cp;

import java.util.*;
import modelling.*;

public class MACSolver extends AbstractSolver {

        public MACSolver(Set<Variable> variables, Set<Constraint> contraintes){
        super(variables, contraintes);
    }

    @Override
    public Map<Variable, Object> solve() {
        Map<Variable, Set<Object>> domaines = new HashMap<>();
        for (Variable var : super.variables) {
            Set<Object> domain = new HashSet<>(var.getDomain());
            domaines.put(var, domain);// recuperer dans le map chaque variable avec son domaine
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

        // retirer une variable dans la liste variablesNonAssigner
        Variable var = variablesNonAssigner.removeFirst();

        // on assigne des valeur au variable non assignees
        for (Object valeur : domaines.get(var)) {
            affectation.put(var, valeur);

            // verifie si l'assignation partielle satisfait les contrainte ou pas 
            if (isConsistent(affectation)) {
                // appelle recursive pour assigner les autre variable
                Map<Variable, Object> result = mac(affectation, variablesNonAssigner, domaines);
                if (result != null) {
                    return result; // Solution trouvée
                }
            }
            
            // si la valeur actuelle ne satisfait pas les contraintes on l'annulle
            affectation.remove(var);
        }

        // on remet var dans la liste des variables non assignées on fait le backtrack
        variablesNonAssigner.addFirst(var);

        return null; // aucune solution n'a ete trouve pour var
    }
}