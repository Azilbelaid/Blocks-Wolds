package cp;

import java.util.*;
import modelling.*;

public class NbConstraintsVariableHeuristic implements VariableHeuristic{
    public Set<Constraint> contraintes;
    public boolean boolPrefer;
    public NbConstraintsVariableHeuristic(Set<Constraint> contraintes, boolean boolPrefer){
        this.contraintes=contraintes;
        this.boolPrefer=boolPrefer;
    }

    @Override 
    public Variable best(Set<Variable> variables, Map<Variable, Set<Object>> domaines){
        Variable bestVar = null;
        int bestCont;
        if (this.boolPrefer){
            //les variables apparaissant dans le plus de contraintes ( true)
            bestCont = Integer.MIN_VALUE;
        }
        else {
            //ou dans le moins de contraintes ( false).
            bestCont = Integer.MAX_VALUE;
        }

        //Parcourire l'ensembles des variables
        for (Variable var : variables){
            int constraintCount = 0;
            
            //Parcourire l'ensemble des contraintes 
            for(Constraint c1 : contraintes){
                //Compter combien de contraintes impliquent la variable var
                if(c1.getScope().contains(var)){
                    constraintCount++;
                }
            }

            if(this.boolPrefer){
                if(constraintCount > bestCont){
                    bestCont = constraintCount;
                    bestVar = var;
                }
            }else{
                if(constraintCount < bestCont){
                    bestCont = constraintCount;
                    bestVar = var;
                }
            }
        }

        return bestVar;
    }
}