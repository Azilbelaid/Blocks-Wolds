package datamining;

import modelling.*;
import java.util.*;

public abstract class AbstractAssociationRuleMiner implements AssociationRuleMiner {
    public BooleanDatabase database;

    public AbstractAssociationRuleMiner(BooleanDatabase database) {
        this.database = database;
    }

    @Override
    public BooleanDatabase getDatabase() {
        return this.database;
    }

    @Override
    public abstract Set<AssociationRule> extract(float frequenceMin, float confianceMin);

    public static float frequency(Set<BooleanVariable> items, Set<Itemset> itemsets) {
        for (Itemset itemset : itemsets) {
            // Vérifier si l'itemset contient exactement les mêmes items
            if (itemset.getItems().equals(items)) {
                return itemset.getFrequency();
            }
        }
        throw new IllegalArgumentException(" l’ensemble d’items n’apparait pas dansl’ensemble d’itemsets");
    }

    public static float confidence(Set<BooleanVariable> premisse, Set<BooleanVariable> conclusion,
            Set<Itemset> itemsets) {
        // Obtenir la fréquence de la prémisse (X)
        float frequencePremisse = frequency(premisse, itemsets);
        if (frequencePremisse == 0) {
            throw new IllegalArgumentException("La prémisse n'a pas été trouvée dans les itemsets");
        }
        // Créer l'ensemble X ∪ Y (union de la prémisse et de la conclusion)
        // et claculer sa frequence
        Set<BooleanVariable> unionXY = new HashSet<>(premisse);
        unionXY.addAll(conclusion);
        float frequenceUnionXY = frequency(unionXY, itemsets);
        // Calculer et retourner la confiance
        return frequenceUnionXY / frequencePremisse;
    }
}
