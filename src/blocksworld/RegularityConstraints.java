package blocksworld;

import java.util.*;
import modelling.*;

public class RegularityConstraints{

    protected Set<Constraint> constrainteReguliere = new HashSet<>();
    BlockWorldConstraint monde;
    
    public RegularityConstraints(BlockWorldConstraint monde) {
        this.monde = monde;
        creerContrainteReguliere();
    }

    /*Cette methode  a pour but de créer une configuration régulière 
    en maintenant un écart constant entre chaque deux bloc pour éviter l' effet circulaire .
     */
    public void creerContrainteReguliere() {

        LinkedList<Variable> blocsVariables = monde.getVariablesON(); 
       
        for (Variable bloc1 : blocsVariables) {
            int numBloc1 = Integer.parseInt(bloc1.getName().replaceAll("\\D+", ""));

            for (Variable bloc2 : blocsVariables) {
                
                int numBloc2 = Integer.parseInt(bloc2.getName().replaceAll("\\D+", ""));
                Set<Object> DomaineB2 = new HashSet<>();
                if (numBloc1 != numBloc2) { 
                    
                    int ecartAttendu = (numBloc1 - numBloc2);
                    for (Variable bloc3 : blocsVariables) {

                        int numBloc3 = Integer.parseInt(bloc3.getName().replaceAll("\\D+", ""));

                        if(numBloc1 != numBloc3 && numBloc2 != numBloc3){
                                                        
                            if (ecartAttendu == (numBloc2-numBloc3)) {

                                DomaineB2.add(numBloc3); 
                                
                            }
                        }
                    }
                    for (BooleanVariable pile : monde.getVariablesFreeP()) {
                        DomaineB2.add(-(Integer.parseInt(pile.getName().replaceAll("\\D+", ""))+1));
                    }
                    /*  si le bloc1 est pose sur le bloc 2 Alors le bloc2  doit etre 
                    pose sur bloc3 (qui garde le meme ecart) ou quelque soit la pile*/  
                    Implication constraint = new Implication(bloc1, Set.of(numBloc2), bloc2, DomaineB2);
                    constrainteReguliere.add(constraint);
                                    
                }
            }
        }
    }

    public Set<Constraint> getContraintesRegulieres() {
        return constrainteReguliere;
    }


}
