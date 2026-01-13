package cp;

import java.util.*;
import modelling.*;

public interface VariableHeuristic{
    public Variable best(Set<Variable> var, Map<Variable, Set<Object>> domaines);
}