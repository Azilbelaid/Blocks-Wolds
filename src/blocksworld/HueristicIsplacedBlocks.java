package blocksworld;

import java.util.*;
import modelling.*;
import planning.*;

public class HueristicIsplacedBlocks implements Heuristic {

    private BasicGoal goal;

    public HueristicIsplacedBlocks(BasicGoal goal ) {
        this.goal = goal ;
    }

    
    ///  h1(s) = nombre de blocs dont on_b != on_b dans l'état but.
    
    @Override
    public float estimate(Map<Variable, Object> etatCourant) {
        float h = 0;

        for (Variable on_b : etatCourant.keySet()) {
            Object valCourante = etatCourant.get(on_b);
            Object valBut      = this.goal.getGoal().get(on_b);

            if (valCourante == null || valBut == null) {
                throw new IllegalArgumentException("Etat incomplet pour " + on_b.getName());
            }

            if (!valCourante.equals(valBut)) {
                h++;
            }
        }

        return h;
    }
}
