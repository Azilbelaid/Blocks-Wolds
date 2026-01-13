package cp;

import java.util.*;
import modelling.*;

public class BacktrackSolver extends AbstractSolver{

    public BacktrackSolver(Set<Variable> variables, Set<Constraint> contraintes){
        super(variables, contraintes);
    }
    @Override
    public Map<Variable, Object> solve(){
        //Liste des variables non assigner
        LinkedList<Variable> variablesNonAssigner = new LinkedList<>(super.variables);
        //liste des variable instancier 
        Map<Variable,Object> partialInstantiation = new HashMap<>();
        return BT(variablesNonAssigner, partialInstantiation);
    }

    private Map<Variable,Object> BT(LinkedList<Variable> variablesNonAssigner, Map<Variable,Object> partialInstantiation ){
        if(variablesNonAssigner.isEmpty()){
            return partialInstantiation;
        }

        // choisir une variable non encore instanciée
        Variable v = variablesNonAssigner.pollFirst();

        // choisir une valeur dans le domaine de v
        for (Object xi : v.getDomain()){
            Map<Variable,Object> n = new HashMap<>(partialInstantiation);
            n.put(v,xi);
            if(isConsistent(n)){
                Map<Variable, Object> r = BT(variablesNonAssigner, n);
                if(r != null){
                    return r;
                }
            }
        }
        variablesNonAssigner.add(v);
        return null;
    }
}