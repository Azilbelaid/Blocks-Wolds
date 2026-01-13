package cp;

import java.util.*;
import modelling.*;

public class ArcConsistency {
    private Set<Constraint> contraintes;

    public ArcConsistency(Set<Constraint> contraintes) {
        for (Constraint contrainte : contraintes) {
            Set<Variable> scope = contrainte.getScope();
            if (scope.size() != 1 && scope.size() != 2) {
                throw new IllegalArgumentException("Les contraintes doivent être unaires ou binaires");
            }
        }
        this.contraintes = contraintes;
    }

    public boolean enforceNodeConsistency(Map<Variable, Set<Object>> domaines){
        boolean isConsistent = true;
        
        for (Variable var : domaines.keySet()){
            Set<Object> valeursASupprimer = new HashSet<>();
            
            for(Constraint contraint : this.contraintes){
                Set<Variable> scope = contraint.getScope();
                
                if(scope.size() == 1 && scope.contains(var)) {
                    //Créer une copie de Domain de la var pour eviter l'erreur (On peut pas modifier et parcourire un domain en meme temps  )
                    Set<Object> copieDomain = new HashSet<>(domaines.get(var));
                    
                    for(Object valeur : copieDomain){
                        Map<Variable,Object> affectationTemp = new HashMap<>();
                        affectationTemp.put(var, valeur);
                        if(!contraint.isSatisfiedBy(affectationTemp)){
                            valeursASupprimer.add(valeur);
                        }
                    }
                }
            }
            if(!valeursASupprimer.isEmpty()){
                domaines.get(var).removeAll(valeursASupprimer);
            }
            if(domaines.get(var).isEmpty()){
                isConsistent = false;
            }
        }
        return isConsistent;
    }

    public boolean revise(Variable v1, Set<Object> d1, Variable v2, Set<Object> d2) {
        boolean supression = false;// indicateur pour savoir si ya des valeur supprimees ou pas
        Set<Object> copieD1 = new HashSet<>(d1);
        
        //Parcourire le domain de d1 
        for (Object valeur1 : copieD1) { 
            boolean viable = false; // Indique si valeur1 peut rester dans le domaine de v1

            for (Object valeur2 : d2) {
                boolean toutSatisfait = true;// indque que toutes les contraintes sont satisfaites
                for (Constraint contrainte : contraintes) {
                    Set<Variable> scope = contrainte.getScope();
                    
                    if (scope.size() == 2 && scope.contains(v1) && scope.contains(v2)) {
                        Map<Variable, Object> assignmentTemp = new HashMap<>();
                        assignmentTemp.put(v1, valeur1);
                        assignmentTemp.put(v2, valeur2);
                        if (!contrainte.isSatisfiedBy(assignmentTemp)) {// si la contrainte n est pas satisfaite
                            toutSatisfait = false;
                            break;
                        }
                    }
                }
                if (toutSatisfait) {
                    viable = true;
                    break;
                }
            }
            if (!viable) {// pour valeur1 il existe pas une valeur dans D2 qui satisfait la contrainte
                d1.remove(valeur1); // Supprimer valeur1 de D1
                supression = true; // Marquer qu'une valeur a été supprimée
            }
        }
        return supression;
    }

    public boolean ac1 (Map<Variable, Set<Object>> domaines){
        if(!enforceNodeConsistency(domaines)){
            return false;
        }

        boolean change = true; 
        while(change){
            change=false;

            for (Variable v1 : domaines.keySet()){
                for (Variable v2 : domaines.keySet()){
                    if(!v1.equals(v2)){
                        boolean revise;
                        revise = revise(v1, domaines.get(v1), v2, domaines.get(v2));
                        if(revise){
                            change=true;
                        }
                    }
                }
            }
        }

        for(Set<Object> domain : domaines.values()){
            if(domain.isEmpty()){
                return false;
            }
        }
        
        return true;
    }
}
