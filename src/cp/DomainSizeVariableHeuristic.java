package cp;

import java.util.*;
import modelling.*;

public class DomainSizeVariableHeuristic implements VariableHeuristic{
    public boolean boolPrefer;
    public DomainSizeVariableHeuristic(boolean boolPrefer){
        this.boolPrefer=boolPrefer;
    }

    @Override 
    public Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domaines){
        Variable bestVar = null;
        int bestDomain;
        if (this.boolPrefer){
            // les variables avec le plus grand domaine ( true)
            bestDomain = Integer.MIN_VALUE;
        }
        //ou avec le plus petit domaine ( false)
        else {
            bestDomain = Integer.MAX_VALUE;
        }

        //Parcourire l'ensembles des variables
        for (Variable var : variables){
            int domainSize = domaines.get(var).size();
            

            if(this.boolPrefer){
                if(domainSize > bestDomain){
                    bestDomain = domainSize;
                    bestVar = var;
                }
            }else{
                if(domainSize < bestDomain){
                    bestDomain = domainSize;
                    bestVar = var;
                }
            }
        }

        return bestVar;
    }



}