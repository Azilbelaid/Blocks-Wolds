package modelling;

import java.util.Map;
import java.util.Set;
import java.util.*;

public class UnaryConstraint implements Constraint {
    private final Variable v1;
    private final Set<Object> s1;

    public UnaryConstraint(Variable v1, Set<Object> s1) {
        if (v1 == null || s1 == null ) {
            throw new IllegalArgumentException("Arguments ne doivent pas être null");
        }
        this.v1 = v1;
        this.s1 = s1;

    }

    @Override
    public Set<Variable> getScope() {
        Set<Variable> scope = new HashSet<>();
        scope.add(v1);
        return scope;
    }

        @Override
    public boolean isSatisfiedBy(Map<Variable, Object> assignment) {
        if (assignment == null) {
            throw new IllegalArgumentException("Affectation null");
        }
        if (!assignment.containsKey(v1)) {
            throw new IllegalArgumentException("Affectation incomplète : variable manquante");
        }

        Object val = assignment.get(v1);
        return s1.contains(val);
    }

}