package blocksworld;

import java.util.*;
import modelling.*;

public class BlocsDataBase {

    private Set<BooleanVariable> VariablesOnTables;
    private Set<BooleanVariable> VariablesOnBB;
    private Set<BooleanVariable> VariablesFixed;
    private Set<BooleanVariable> VariablesFreep;

    private int nbrBlocs;
    private int nbrPile;

    public BlocsDataBase(int nbrBlocs, int nbrPile) {
        this.nbrBlocs = nbrBlocs;
        this.nbrPile = nbrPile;
        VariablesOnTables = new HashSet<>();
        VariablesOnBB = new HashSet<>();
        VariablesFixed = new HashSet<>();
        VariablesFreep = new HashSet<>();
    }

    // Création de toutes les variables booléennes
    public void creerVariables() {
        // Création des variables pour chaque couple de blocs différents {b, b'}
        for (int b = 0; b < nbrBlocs; b++) {
            for (int bPrime = 0; bPrime < nbrBlocs; bPrime++) {
                if (b != bPrime) {
                    VariablesOnBB.add(new BooleanVariable("on" + b + "_" + bPrime));
                }
            }
        }

        // Création des variables onTable_b,p pour chaque bloc b dans chaque pile p
        for (int b = 0; b < nbrBlocs; b++) {
            for (int p = 0; p < nbrPile; p++) {
                VariablesOnTables.add(new BooleanVariable("onTable" + b + "_" + p));
            }
        }

        // Création des variables fixed_b pour chaque bloc
        for (int b = 0; b < nbrBlocs; b++) {
            VariablesFixed.add(new BooleanVariable("fixed" + b));
        }

        // Création des variables free_p pour chaque pile
        for (int p = 0; p < nbrPile; p++) {
            VariablesFreep.add(new BooleanVariable("free" + p));
        }
    }

    // Renvoie l'ensemble de toutes les variables (utile pour créer la BooleanDatabase)
    public Set<BooleanVariable> getAllBooleanVariables() {
        Set<BooleanVariable> all = new HashSet<>();
        all.addAll(VariablesOnBB);
        all.addAll(VariablesOnTables);
        all.addAll(VariablesFixed);
        all.addAll(VariablesFreep);
        return all;
    }

    /*
     * Cette méthode renvoie l'ensemble des variables booléennes vraies
     * correspondant à un état du monde (liste de piles).
     */
    public Set<BooleanVariable> extraitreBoolVariable(List<List<Integer>> etat) {

        if (etat.size() != nbrPile) {
            throw new IllegalArgumentException("Nombre de piles dans l'état différent de nbrPile.");
        }

        Set<BooleanVariable> booleanVariables = new HashSet<>();

        // On commence par considérer tous les blocs comme "fixed"
        for (int b = 0; b < nbrBlocs; b++) {
            booleanVariables.add(new BooleanVariable("fixed" + b));
        }

        // On parcourt chaque pile pour poser onTable, on, et corriger fixed
        for (int p = 0; p < nbrPile; p++) {
            List<Integer> pile = etat.get(p);

            if (pile.isEmpty()) {
                // Si la pile est vide, free_p doit être true
                booleanVariables.add(new BooleanVariable("free" + p));
            } else {
                // Si la pile n'est pas vide, on gère les variables
                // Bloc du bas : onTable_b,p = true
                int blocBas = pile.get(0);
                verifierBloc(blocBas);
                String nomOnTable = "onTable" + blocBas + "_" + p;
                booleanVariables.add(new BooleanVariable(nomOnTable));

                // Relations "on" (bloc au-dessus, bloc en dessous)
                for (int i = 1; i < pile.size(); i++) {
                    int blocDessus = pile.get(i);
                    int blocDessous = pile.get(i - 1);
                    verifierBloc(blocDessus);
                    verifierBloc(blocDessous);

                    String nomOn = "on" + blocDessus + "_" + blocDessous;
                    booleanVariables.add(new BooleanVariable(nomOn));
                }

                // Bloc du haut : il n'est pas fixed
                int blocHaut = pile.get(pile.size() - 1);
                booleanVariables.remove(new BooleanVariable("fixed" + blocHaut));
            }
        }

        return booleanVariables;
    }

    private void verifierBloc(int b) {
        if (b < 0 || b >= nbrBlocs) {
            throw new IllegalArgumentException("Indice de bloc invalide : " + b);
        }
    }

    // Accesseurs pour les variables
    public Set<BooleanVariable> getVariablesOnBB() {
        return VariablesOnBB;
    }

    public Set<BooleanVariable> getVariablesOnTables() {
        return VariablesOnTables;
    }

    public Set<BooleanVariable> getVariablesFixed() {
        return VariablesFixed;
    }

    public Set<BooleanVariable> getVariablesFreep() {
        return VariablesFreep;
    }
}
