package planning;
import java.util.*;
import modelling.Variable;

public class DijkstraPlanner implements Planner {

    private Map<Variable, Object> initialState;
    private Set<Action> actions;
    private Goal goal;
    private int countNoeudsExplores;
    private boolean countNoeudsActive;

    public DijkstraPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal) {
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
    public Map<Variable, Object> getInitialState() {
        return initialState;
        }

    @Override
    public Set<Action> getActions() {
        return actions;
        }

    @Override
    public Goal getGoal() {
        return goal;
        }

    @Override
    public List<Action> plan() {
        return dijkstra();
    }

    private List<Action> dijkstra() {
        Map<Map<Variable, Object>, Double> distance = new HashMap<>();
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        Map<Map<Variable, Object>, Action> plan = new HashMap<>();
        Set<Map<Variable, Object>> open = new HashSet<>();

        distance.put(initialState, 0.0);
        father.put(initialState, null);
        open.add(initialState);

        while (!open.isEmpty()) {
            //choisir l’état avec la plus petite distance
            Map<Variable, Object> current = argmin(open, distance);
            open.remove(current);
            
            if (this.countNoeudsActive) {
                this.countNoeudsExplores++;
            }

            if (goal.isSatisfiedBy(current)) {
                return reconstructPlan(father, plan, current);
            }

            for (Action action : actions) {
                if (action.isApplicable(current)) {
                    Map<Variable, Object> next = action.successor(current);

                    distance.putIfAbsent(next, Double.POSITIVE_INFINITY);

                    double newDist = distance.get(current) + action.getCost();
                    if (newDist < distance.get(next)) {
                        distance.put(next, newDist);
                        father.put(next, current);
                        plan.put(next, action);
                        open.add(next);
                    }
                }
            }
        }
        return null;
    }

    //Trouver le meilleur état (plus petit coût)
    private Map<Variable, Object> argmin(Set<Map<Variable, Object>> open, Map<Map<Variable, Object>, Double> distance) {
        Map<Variable, Object> best = null;
        double bestDist = Double.POSITIVE_INFINITY;
        for (Map<Variable, Object> state : open) {
            double d = distance.get(state);
            if (d < bestDist) {
                bestDist = d;
                best = state;
            }
        }
        return best;
    }

    //Reconstruire le plan
    private List<Action> reconstructPlan(
            Map<Map<Variable, Object>, Map<Variable, Object>> father,
            Map<Map<Variable, Object>, Action> plan,
            Map<Variable, Object> goalState) {

        List<Action> actions = new ArrayList<>();
        Map<Variable, Object> current = goalState;

        while (father.get(current) != null) {
            actions.add(plan.get(current));
            current = father.get(current);
        }

        Collections.reverse(actions);
        return actions;
    }
}
