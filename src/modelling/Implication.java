package modelling;

import java.util.Map;
import java.util.Set;
import java.util.*;

public class Implication implements Constraint {
    private final Variable v1;
    private final Set<Object> s1;
    private final Variable v2;
    private final Set<Object> s2;

    /**
     * Contrainte de la forme (v1 ∈ S1) → (v2 ∈ S2)
     */
    public Implication(Variable v1, Set<Object> s1, Variable v2, Set<Object> s2) {
        if (v1 == null || v2 == null || s1 == null || s2 == null) {
            throw new IllegalArgumentException("Arguments ne doivent pas être null");
        }
        this.v1 = v1;
        this.s1 = s1;
        this.v2 = v2;
        this.s2 = s2;
    }

@Override
public Set<Variable> getScope() {
    Set<Variable> scope = new HashSet<>();
    scope.add(v1);
    scope.add(v2);
    return scope;
}

    @Override
    public boolean isSatisfiedBy(Map<Variable, Object> assignment) {
        if (assignment == null) {
            throw new IllegalArgumentException("Affectation null");
        }
        if (!assignment.containsKey(v1) || !assignment.containsKey(v2)) {
            throw new IllegalArgumentException("Affectation incomplète");
        }

        Object val1 = assignment.get(v1);
        Object val2 = assignment.get(v2);

        // (v1 ∈ S1) → (v2 ∈ S2)
        if (s1.contains(val1)) {
            return s2.contains(val2);
        }
        return true ;
    }
        public String toString() {
        return "(" + v1.getName() + " ∈ " + s1.toString() + ") → (" + v2.getName() + " ∈ " + s2.toString() + ")";
    }
}