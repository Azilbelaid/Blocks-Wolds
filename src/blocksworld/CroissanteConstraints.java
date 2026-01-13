package blocksworld;

import java.util.*;
import modelling.*;

public class CroissanteConstraints  {

   
    protected Set<Constraint> constrainteCroissante = new HashSet<>();
    BlockWorldConstraint monde;

    public CroissanteConstraints(BlockWorldConstraint monde) {
        this.monde = monde;
        creerContrainteCroissante();
    }

    /*Cette methode  a pour but de créer une configuration régulière 
    en maintenant un écart constant entre chaque deux bloc pour éviter l' effet circulaire .
     */
    public void creerContrainteCroissante() {
       
        for (Variable bloc1 : this.monde.getVariablesON()) {
            int numBloc1 = Integer.parseInt(bloc1.getName().replaceAll("\\D+", ""));

            for (Variable bloc2 : this.monde.getVariablesON()) {
                
                int numBloc2 = Integer.parseInt(bloc2.getName().replaceAll("\\D+", ""));
                Set<Object> DomaineB2 = new HashSet<>();
                if(numBloc1 != numBloc2){  
                    if (numBloc1 > numBloc2) { 

                        for (Variable bloc3 : this.monde.getVariablesON()) {
                        
                            int numBloc3 = Integer.parseInt(bloc3.getName().replaceAll("\\D+", ""));

                            if(numBloc1 > numBloc3 && numBloc2 > numBloc3){                            
                                DomaineB2.add(numBloc3); 
                            }

                        }

                        for (BooleanVariable pile : this.monde.getVariablesFreeP()) {
                            DomaineB2.add(-(Integer.parseInt(pile.getName().replaceAll("\\D+", ""))+1));
                        }
                        }
                    /*  si le bloc1 est pose sur le bloc 2 Alors le bloc2  doit etre 
                    pose sur bloc3 (qui garde le meme ecart) ou quelque soit la pile*/  
                    Implication constraint = new Implication(bloc1, Set.of(numBloc2), bloc2, DomaineB2);
                    constrainteCroissante.add(constraint); 
   
                }
                  
                
            }
        }
    }

    
    public Set<Constraint> getContraintesCroissante() {
        return constrainteCroissante;
    }

}
