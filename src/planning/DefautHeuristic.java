package planning;

import java.util.*;
import modelling.*;

public class DefautHeuristic implements Heuristic {
    @Override
    public float estimate(Map<Variable, Object> state) {
        return 0.0f;
    }
}
