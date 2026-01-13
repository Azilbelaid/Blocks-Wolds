package cp;

import java.util.*;
import modelling.*; 

public class RandomValueHeuristic implements ValueHeuristic{
    public Random rand ;

    public RandomValueHeuristic(Random rand ){
        this.rand=rand;
    }

    @Override
    public List<Object> ordering(Variable variable, Set<Object> domain) {
        List<Object> valeurs = new ArrayList<>(domain);
    
         Collections.shuffle(valeurs, rand);//mélanger la liste avec la methode Collections.shuffle 
                                              // rand est le generateur 
        
    
    return valeurs;
}
}