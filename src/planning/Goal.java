package planning;

import java.util.Map;
import java.util.Set;
import java.util.*;
import modelling.*;
public interface Goal {
    boolean isSatisfiedBy(Map<Variable,Object> state);
}