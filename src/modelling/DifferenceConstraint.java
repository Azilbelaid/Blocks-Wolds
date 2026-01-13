package modelling;

import java.util.Map;
import java.util.Set;
import java.util.*;

public class DifferenceConstraint implements Constraint{
    Variable v1 ,v2;
    public DifferenceConstraint(Variable v1 , Variable v2){
        if (v1 == null || v2 == null){
            throw new IllegalArgumentException("erreur");
        }
        this.v1=v1;
        this.v2 = v2 ;
    }

@Override
public Set<Variable> getScope() {
    Set<Variable> scope = new HashSet<>();
    scope.add(v1);
    scope.add(v2);
    return scope;
}


    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> assignment){
        if (!assignment.containsKey(v1) || !assignment.containsKey(v2)){
            throw new IllegalArgumentException("erreur");
        }

        Object val1 = assignment.get(v1);
        Object val2 = assignment.get(v2);

        return !val1.equals(val2);
    }

        public String toString() {
        return "(" + v1.getName() + " ≠ " + v2.getName() + ")";
    }
} 