package blocksworld;

import java.util.*;
import modelling.*;
import planning.*;

public class HeuristicWrongPile implements Heuristic {

    private BasicGoal goal;

    public HeuristicWrongPile(BasicGoal goal) {
        this.goal = goal;
    }

    /// h(s) = nombre de blocs dont le statut "être sur une pile" diffère 
    /// entre l'état courant et l'état but.
    @Override
public float estimate(Map<Variable, Object> etatCourant) {
    float h = 0;

    // Compter le nombre de piles occupées dans l'état courant
    int pilesOccupeesCourant = 0;
    for (Variable freePile : this.goal.getGoal().keySet()) {
        if (freePile.getName().startsWith("free_")) {
            Boolean free = (Boolean) etatCourant.get(freePile);
            if (free != null && !free) {  // Si la pile est occupée
                pilesOccupeesCourant++;
            }
        }
    }

    // Compter le nombre de piles occupées dans l'état but
    int pilesOccupeesBut = 0;
    for (Variable freePile : this.goal.getGoal().keySet()) {
        if (freePile.getName().startsWith("free_")) {
            Boolean free = (Boolean) this.goal.getGoal().get(freePile);
            if (free != null && !free) {  // Si la pile est occupée
                pilesOccupeesBut++;
            }
        }
    }

    // La différence entre les piles occupées dans l'état courant et l'état but
    h = Math.abs(pilesOccupeesCourant - pilesOccupeesBut);

    return h;
}

}
