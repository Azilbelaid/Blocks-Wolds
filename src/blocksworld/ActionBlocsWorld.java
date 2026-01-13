package blocksworld;

import java.util.*;
import modelling.*;
import planning.*;


/*cette classe Génère les actions possibles pour déplacer des blocs dans un 
monde de bloc. Fournit un ensemble d'actions avec préconditions et effets.
 */
public class ActionBlocsWorld extends BlockWorldConstraint {

    private Set<Action> actions;

    public ActionBlocsWorld(int nb, int np) {
        super(nb, np);
        this.actions = new HashSet<>();
        genererActions();
    }

    private void genererActions() {
        for (int b = 0; b < nb; b++) {
            for (int bPrime = 0; bPrime < nb; bPrime++) {
                if (b != bPrime) {
                    // Action 1: Déplacer b du dessus de b' au dessus de b''
                    for (int bDoublePrime = 0; bDoublePrime < nb; bDoublePrime++) {
                        if (bDoublePrime != b && bDoublePrime != bPrime) {
                            actions.add(deplacementBlocSurBloc(b, bPrime, bDoublePrime));
                        }
                    }
                    // Action2: Déplacer b du dessus de b' vers une pile vide p
                    for (int p = 0; p < np; p++) {
                        actions.add(deplacementBlocSurPileVide(b, bPrime, p));
                    }
                }
            }
            // Action 3: Déplacer b d'une pile vers le dessus d'un bloc b'
            for (int bPrime = 0; bPrime < nb; bPrime++) {
                if (b != bPrime) {
                    for (int p = 0; p < np; p++) {
                        actions.add(deplacementPileVersBloc(b, p, bPrime));
                    }
                }
            }
            // Action 4: Déplacer b d'une pile vers une autre pile vide p'
            for (int p = 0; p < np; p++) {
                for (int pPrime = 0; pPrime < np; pPrime++) {
                    if (p != pPrime) {
                        actions.add(deplacementPileVersPile(b, p, pPrime));
                    }
                }
            }
        }
    }

    // méthode pour deplacer le bloc b de dessus de b' vers b''
    private Action deplacementBlocSurBloc(int b, int bPrime, int bDoublePrime) {
        Variable onB = getVariablesON().get(b);
        BooleanVariable fixedB = getVariablesFixedB().get(b);
        BooleanVariable fixedBPrime = getVariablesFixedB().get(bPrime);
        BooleanVariable fixedBDoublePrime = getVariablesFixedB().get(bDoublePrime);

        Map<Variable, Object> preconditions = new HashMap<>();
        Map<Variable, Object> effets = new HashMap<>();

        preconditions.put(onB, bPrime);
        preconditions.put(fixedB, false);
        preconditions.put(fixedBDoublePrime, false);

        effets.put(onB, bDoublePrime);
        effets.put(fixedBPrime, false);
        effets.put(fixedBDoublePrime, true);

        return new BasicAction(preconditions, effets, 1);
    }

    // methode pour deplacer b qu'est sur le dessus de b' vers p
    private Action deplacementBlocSurPileVide(int b, int bPrime, int p) {
        Variable onB = getVariablesON().get(b);
        BooleanVariable fixedB = getVariablesFixedB().get(b);
        BooleanVariable fixedBPrime = getVariablesFixedB().get(bPrime);
        BooleanVariable freeP = getVariablesFreeP().get(p);

        Map<Variable, Object> preconditions = new HashMap<>();
        Map<Variable, Object> effets = new HashMap<>();

        preconditions.put(onB, bPrime);
        preconditions.put(fixedB, false);
        preconditions.put(freeP, true);

        effets.put(onB, -(p+1));
        effets.put(fixedBPrime, false);
        effets.put(freeP, false);

        return new BasicAction(preconditions, effets, 1);
    }

    // cette methode de deplacement de bloc sue pile vers le dessus d un bloc
    private Action deplacementPileVersBloc(int b, int p, int bPrime) {
        Variable onB = getVariablesON().get(b);
        BooleanVariable fixedB = getVariablesFixedB().get(b);
        BooleanVariable fixedBPrime = getVariablesFixedB().get(bPrime);
        BooleanVariable freeP = getVariablesFreeP().get(p);

        Map<Variable, Object> preconditions = new HashMap<>();
        Map<Variable, Object> effects = new HashMap<>();

        preconditions.put(onB, -(p + 1));
        preconditions.put(fixedB, false);
        preconditions.put(fixedBPrime, false);

        effects.put(onB, bPrime);
        effects.put(freeP, true);
        effects.put(fixedBPrime, true);

        return new BasicAction(preconditions, effects, 1);
    }

    // cette methode de deplacement bloc b sur pile vers autre pile
    private Action deplacementPileVersPile(int b, int p, int pPrime) {

        Variable onB = getVariablesON().get(b);
        BooleanVariable freeP = getVariablesFreeP().get(p);
        BooleanVariable freePPrime = getVariablesFreeP().get(pPrime);
        BooleanVariable fixedB = getVariablesFixedB().get(b);

        Map<Variable, Object> preconditions = new HashMap<>();
        Map<Variable, Object> effects = new HashMap<>();

        preconditions.put(onB, -(p + 1));
        preconditions.put(freePPrime, true);
        preconditions.put(fixedB, false);

        effects.put(onB, -(pPrime + 1));
        effects.put(freeP, true);
        effects.put(freePPrime, false);

        return new BasicAction(preconditions, effects, 1);
    }

    public Set<Action> getActions() {
        return actions;
    }
}

