package planning;

import java.util.*;
import modelling.*;

public class DFSPlanner implements Planner{
    private Map<Variable, Object> initialState;
    private Set<Action> actions;
    private Goal goal;
    private int countNoeudsExplores;
    private boolean countNoeudsActive;
    
    public DFSPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
        this.countNoeudsExplores = 0;
        this.countNoeudsActive = false;
    }

    // méthode pour activer ou désactiver le comptage des noeuds explores
    public void activateNodeCount(boolean activate) {
        this.countNoeudsActive = activate;
    }
    
    public int getCountnoeudsExplores(){
        return this.countNoeudsExplores;
    }


    @Override
    public Map<Variable, Object> getInitialState(){
        return this.initialState;
    }

    @Override
    public Set<Action> getActions(){
        return this.actions;
    }
    
    @Override
    public Goal getGoal(){
        return this.goal;
    }

    @Override
    public List<Action> plan(){
        Set<Map<Variable, Object>> closed = new HashSet<>();
        List<Action> plan = new ArrayList<>();
        return dfs(initialState, plan, closed);
    }

    public List<Action> dfs(Map<Variable,Object> state, List<Action> plan, Set<Map<Variable, Object>> closed ){
        
        if (goal.isSatisfiedBy(state)){
            return plan; 
        }
        closed.add(state);
        if (this.countNoeudsActive) {
            this.countNoeudsExplores++;
        }
        for (Action action : actions){
            if (action.isApplicable(state)){
                Map<Variable,Object> next = action.successor(state);
                if(!closed.contains(next)){
                    plan.add(action);
                    List<Action> subplan = dfs(next, plan, closed);
                    if (subplan != null) {
                        return subplan; // plan trouvé
                    }
                    plan.remove(plan.size() - 1); // backtrack
                }
            }
        }
        // Aucun plan trouvé depuis cet état
        return null;
    }

}