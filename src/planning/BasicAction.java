package planning; 

import modelling.*;
import java.util.*;

    public class BasicAction implements Action {



    private final Map<Variable, Object> precondition;
    private final Map<Variable, Object> effet;
    private final int cout;

    public BasicAction (Map<Variable, Object> precondition , Map<Variable, Object> effet, int cout){
        this.precondition = precondition;
        this.effet = effet;
        this.cout=cout;
    }


    @Override
    public boolean isApplicable(Map<Variable, Object> state) {
        for (Variable v : precondition.keySet()) {
            if (!state.containsKey(v)) return false;
            if (!state.get(v).equals(precondition.get(v))) return false;
        }
        return true;
    }

    @Override
    public Map<Variable,Object> successor(Map<Variable, Object> state ){
        Map<Variable, Object> newState = new HashMap<>(state);

        for(Variable var : effet.keySet()){
            Object nvValeur = effet.get(var);
            newState.put(var,nvValeur);
        }
        return newState;
    }

    @Override
    public int getCost() {
        return cout;
    }
    public Map<Variable, Object> getPrecondition(){
        return this.precondition;
    }

    public Map<Variable, Object> getEffet(){
        return this.effet;
    }

    
    public String toString() {
    return "Action(pre=" + this.precondition + ", eff=" + this.effet + ", cost=" + this.cout + ")";
}

}