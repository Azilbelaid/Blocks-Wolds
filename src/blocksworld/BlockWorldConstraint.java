package blocksworld;

import java.util.*;
import modelling.*;

public class BlockWorldConstraint extends BlocksWorldModelling {

    public Set<Constraint> constraints;

    public BlockWorldConstraint(int nb, int np) {
        super(nb, np);
        constraints = new HashSet<>();
        creerContraintes();
    }
    

    public void creerContraintes() {
        // Contrainte1 : Différence entre les blocs
        for (int b = 0; b < nb; b++) {
            for (int b1 = b + 1; b1 < nb; b1++) {
                Constraint differenceConstraint = new DifferenceConstraint(variablesON.get(b), variablesON.get(b1));
                constraints.add(differenceConstraint);
            }
        }

        // Contrainte2 : Si un bloc b est sur b', alors fixedb' = true
        Set<Object> domaineFixed = Set.of(true); // Domaine pour fixedb
        for (int b = 0; b < nb; b++) {
            for (int bPrime = 0; bPrime < nb; bPrime++) {
                if (b != bPrime) {
                    Set<Object> domaineOnb = Set.of(bPrime); // Domaine pour onb
                    Implication fixedConstraint = new Implication(getVariablesON().get(b), domaineOnb, getVariablesFixedB().get(bPrime), domaineFixed);
                    constraints.add(fixedConstraint);
                }
            }
        }

        // Contrainte3 : Si un bloc b est sur p, alors freep = false
        Set<Object> domaineFree = Set.of(false); // Domaine pour freep
        for (int b = 0; b < nb; b++) {
            for (int p = 0; p < np; p++) {
                Set<Object> domaineOnb = Set.of(-(p + 1)); // Domaine pour onb
                Implication freeConstraint = new Implication(getVariablesON().get(b), domaineOnb, getVariablesFreeP().get(p), domaineFree);
                constraints.add(freeConstraint);
            }
        }
    }



    public void afficherContraintes() {
        System.out.println("=== Contraintes du monde des blocs ===");
        for (Constraint c : constraints) {
            System.out.println(c);
        }
        System.out.println("Nombre total : " + constraints.size());
    }

    public Set<Constraint> getConstraints() {
        return constraints;
    }
}
