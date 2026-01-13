package planning;

import java.util.*;
import modelling.*;

public class AStarPlanner implements Planner {

    private Map<Variable, Object> initialState;
    private Set<Action> actions;
    private Goal goal;
    private Heuristic heuristic;
    private int countNoeudsExplores;
    private boolean countNoeudsActive;

    public AStarPlanner(Map<Variable, Object> initialState, Set<Action> actions, Goal goal, Heuristic heuristic) {
        this.initialState = initialState;
        this.actions = actions;
        this.goal = goal;
        this.heuristic = heuristic;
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
        return aStar();
    }

    private List<Action> aStar() {
        Map<Map<Variable, Object>, Double> distance = new HashMap<>(); // g(n)
        Map<Map<Variable, Object>, Double> value = new HashMap<>();    // f(n) = g(n)+h(n)
        Map<Map<Variable, Object>, Map<Variable, Object>> father = new HashMap<>();
        Map<Map<Variable, Object>, Action> plan = new HashMap<>();
        Set<Map<Variable, Object>> open = new HashSet<>();

        distance.put(initialState, 0.0);
        value.put(initialState, (double) heuristic.estimate(initialState));
        father.put(initialState, null);
        open.add(initialState);

        while (!open.isEmpty()) {

            Map<Variable, Object> current = argmin(open, value);

            if (goal.isSatisfiedBy(current)) {
                return reconstructPlan(father, plan, current);
            }

            open.remove(current);
            if (this.countNoeudsActive) {
                this.countNoeudsExplores++;
            }

            for (Action action : actions) {
                if (action.isApplicable(current)) {
                    Map<Variable, Object> next = action.successor(current);

                    distance.putIfAbsent(next, Double.POSITIVE_INFINITY);

                    double newDist = distance.get(current) + action.getCost();
                    if (newDist < distance.get(next)) {
                        distance.put(next, newDist);
                        value.put(next, newDist + heuristic.estimate(next));
                        father.put(next, current);
                        plan.put(next, action);
                        open.add(next);
                    }
                }
            }
        }
        return null;
    }

    // Trouve l’état avec la plus petite valeur f(n)
    private Map<Variable, Object> argmin(Set<Map<Variable, Object>> open, Map<Map<Variable, Object>, Double> value) {
        Map<Variable, Object> best = null;
        double bestVal = Double.POSITIVE_INFINITY;
        for (Map<Variable, Object> state : open) {
            double v = value.getOrDefault(state, Double.POSITIVE_INFINITY);
            if (v < bestVal) {
                bestVal = v;
                best = state;
            }
        }
        return best;
    }

    // Reconstruit le plan en suivant father + planMap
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
