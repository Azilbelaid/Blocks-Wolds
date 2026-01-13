package planning;

import java.util.Map;
import java.util.Set;
import java.util.*;
import modelling.*;

public class BFSPlanner implements Planner{
    private Map<Variable, Object> initialState;
    private Set<Action> actions;
    private Goal goal;
    private int countNoeudsExplores;
    private boolean countNoeudsActive;
    
    public BFSPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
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
        
        
        return bfs(initialState);
    }

    public List<Action> bfs(Map<Variable, Object> state) {

        Queue<Map<Variable, Object>> open = new LinkedList<>();
        Set<Map<Variable, Object>> closed = new HashSet<>();
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        Map<Map<Variable, Object>, Action> planMap = new HashMap<>();

        open.add(state);
        closed.add(state);
        father.put(state, null);

        if (goal.isSatisfiedBy(state)) {
            return new ArrayList<>(); // but déjà atteint
        }

        while (!open.isEmpty()) {
            Map<Variable, Object> current = open.poll();

            for (Action action : actions) {
                if (action.isApplicable(current)) {
                    Map<Variable, Object> next = action.successor(current);

                    if (!closed.contains(next) && !open.contains(next)) {
                        father.put(next, current);
                        planMap.put(next, action);

                        if (goal.isSatisfiedBy(next)) {
                            return reconstructionPlan(father, planMap, next);
                        }

                        open.add(next);
                        closed.add(next);
                        if (this.countNoeudsActive) {
                            this.countNoeudsExplores++;
                        }
                    }
                }
            }
        }

        // Aucun plan trouvé
        return null;
    }
    public List<Action> reconstructionPlan(
            Map<Map<Variable, Object>, Map<Variable, Object>> father,
            Map<Map<Variable, Object>, Action> planMap,
            Map<Variable, Object> goalState) {

        List<Action> plan = new ArrayList<>();
        Map<Variable, Object> current = goalState;

        // remonte du but jusqu'à l'état initial
        while (father.get(current) != null) {
            Action a = planMap.get(current);
            plan.add(a);
            current = father.get(current);
        }

        Collections.reverse(plan);
        return plan;
    }


}