package blocksworld;

import java.util.*;
import modelling.*;

public class BlocksWorldModelling{
    public int nb;
    public int np;
    public Set<Variable> variables; // ensemble de toutes les variables
    public LinkedList<Variable> variablesON;
    public LinkedList<BooleanVariable> variablesFixedB;
    public LinkedList<BooleanVariable> variablesFreeP;

    public BlocksWorldModelling(int nb, int np){
        this.nb = nb;
        this.np = np;
        this.variables = new HashSet<>();
        this.variablesON = new LinkedList<>();
        this.variablesFixedB = new LinkedList<>();
        this.variablesFreeP = new LinkedList<>();
        createVariable();

    }

    private void createVariable(){
        for (int n = 0 ; n< nb; n++){
            Set<Object> domain = new HashSet<>();

            for (int p = 0; p < np; p++) {
                domain.add(-(p + 1));
            }

            for(int m = 0; m < nb; m++){
                if(m != n){
                    domain.add(m);
                }
            }
            Variable on_b = new Variable("on" + n, domain);
            variables.add(on_b);
            variablesON.add(on_b);
        }
        //Variables "fixed_b" 
        for (int b = 0; b < nb; b++) {
            BooleanVariable fixed_b = new BooleanVariable("fixed_" + b);
            variables.add(fixed_b);
            variablesFixedB.add(fixed_b);
        }

        //Variables "free_p"
        for (int p = 0; p < np; p++) {
            BooleanVariable free_p = new BooleanVariable("free_" + p);
            variables.add(free_p);
            variablesFreeP.add(free_p);
        }
    }

    public Set<Variable> getVariables() {
        return variables;
    }

    public LinkedList<Variable> getVariablesON() {
        return variablesON;
    }

    public LinkedList<BooleanVariable> getVariablesFixedB() {
        return variablesFixedB;
    }

    public LinkedList<BooleanVariable> getVariablesFreeP() {
        return variablesFreeP;
    }
    public int getNB(){
        return this.nb;
    }

    public int getNP(){
        return this.np;
    }
    
     // Affiche toutes les variables et leurs domaines.    
    public void afficherVariables() {
        System.out.println("=== Variables du monde des blocs ===");
        for (Variable v : variables) {
            System.out.println(v.getName() + " : " + v.getDomain());
        }
        System.out.println("Nombre total : " + variables.size());
    }

    
}