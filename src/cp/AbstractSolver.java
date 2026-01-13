package cp;

import java.util.*;
import modelling.*;

public abstract class  AbstractSolver implements Solver {

    public Set<Variable> variables;
    public Set<Constraint> contraintes;

    public AbstractSolver  (Set<Variable> variables, Set<Constraint> contraintes ){
        this.variables=variables;
        this.contraintes=contraintes;
    }

    public boolean isConsistent(Map<Variable, Object> affectation){
        for (Constraint constraint : this.contraintes){
            if (affectation.keySet().containsAll(constraint.getScope())) {
                // Si oui, vérifier si la contrainte est satisfaite avec cette assignation
                if (!constraint.isSatisfiedBy(affectation)) {
                    return false;
                }
            }
        }
        return true; // Toutes les contraintes pertinentes sont satisfaites
    }

    public abstract Map<Variable, Object> solve();
}