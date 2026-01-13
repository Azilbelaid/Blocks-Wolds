package planning;

import java.util.Map;
import java.util.Set;
import java.util.*;
import modelling.*;

public class BasicGoal implements Goal {

    private final Map<Variable, Object> but;

    public BasicGoal (Map<Variable,Object> but ){
        this.but=but;
    }

    public Map<Variable, Object> getGoal(){
        return this.but;
    }

    @Override
    public boolean isSatisfiedBy(Map<Variable,Object> state){
        for(Variable var : but.keySet()){
            if (!state.containsKey(var))return false ;
            if (!state.get(var).equals(but.get(var)))return false;
        }
        return true;
    }
}