package datamining;

import modelling.*;
import java.util.*;

public class Apriori extends AbstractItemsetMiner {
    
    public Apriori(BooleanDatabase database) {
        super(database);
    }

    // Méthode pour extraire les singletons fréquents
    public Set<Itemset> frequentSingletons(float frequenceMin) {
        Set<Itemset> frequentSingletons = new HashSet<>();
        Set<BooleanVariable> Items = getDatabase().getItems();
        
        for (BooleanVariable item : Items) {
            Set<BooleanVariable> singletonItemset = new HashSet<>();
            singletonItemset.add(item);
            float frequence = frequency(singletonItemset);

            if (frequence >= frequenceMin) {
                Itemset itemset = new Itemset(singletonItemset, frequence);
                frequentSingletons.add(itemset);
            }
        }
        return frequentSingletons;
    }

    // Méthode statique pour combiner deux ensembles triés
    public static SortedSet<BooleanVariable> combine(SortedSet<BooleanVariable> Ensemble1,
            SortedSet<BooleanVariable> Ensemble2) {
        // Vérifier que les deux ensembles ont la même taille et ne sont pas vides
        if (Ensemble1.size() != Ensemble2.size() || Ensemble1.isEmpty()) {
            return null;
        }
        List<BooleanVariable> list1 = new ArrayList<>(Ensemble1);
        List<BooleanVariable> list2 = new ArrayList<>(Ensemble2);

        // Vérifier les k-1 premiers éléments pour les égalités
        for (int i = 0; i < list1.size() - 1; i++) {
            if (!list1.get(i).equals(list2.get(i))) {
                return null;
            }
        }
        // Récupérer le dernier élément de chaque liste
        BooleanVariable dernierElement1 = list1.get(list1.size() - 1);
        BooleanVariable dernierElement2 = list2.get(list2.size() - 1);

        // Vérifier que les derniers éléments sont différents
        if (dernierElement1.equals(dernierElement2)) {
            return null;
        }

        // Créer et retourner l'ensemble combiné avec le comparateur de
        // AbstractItemsetMiner
        SortedSet<BooleanVariable> combineEnsembles = new TreeSet<>(AbstractItemsetMiner.COMPARATOR);
        // Ajouter tous les éléments de setItem1
        combineEnsembles.addAll(Ensemble1);
        // Ajouter seulement le dernier élément de setItem2
        combineEnsembles.add(dernierElement2);
        return combineEnsembles;
    }

    // Vérifier que tous les sous-ensembles sont fréquents
    public static boolean allSubsetsFrequent(Set<BooleanVariable> itemSet, 
                    Collection<SortedSet<BooleanVariable>> collectionFrequentItemsets) {
        if (itemSet.isEmpty()) {
            return true; // Si l'ensemble est vide, on considère que tous les sous-ensembles sont 
            // présents
        }

        Set<BooleanVariable> copieItemSet = new HashSet<>(itemSet);
        for (BooleanVariable item : itemSet) {
            copieItemSet.remove(item);
            if (!collectionFrequentItemsets.contains(copieItemSet)) {
                return false;
            }
            copieItemSet.add(item);
        }
        return true;
    }

    @Override
    public Set<Itemset> extract(float frequenceMin) {

        // Cette méthode utilise les méthodes précédentes pour extraire tout les itemSet possible
        //dans la base de donnée 

        Set<Itemset> itemsetsResultat = new HashSet<>();
        
        // Etape 1 : Extraire les singletons fréquents (L1)
        Set<Itemset> niveauActuel = frequentSingletons(frequenceMin);
        itemsetsResultat.addAll(niveauActuel);

        // Liste pour stocker les itemsets fréquents de chaque niveau k
        List<SortedSet<BooleanVariable>> ensembleFrequentK = new ArrayList<>();
        
        // Ajouter les singletons fréquents à ensembleFrequentK
        for (Itemset itemset : niveauActuel) {
            SortedSet<BooleanVariable> sortedSet = new TreeSet<>(AbstractItemsetMiner.COMPARATOR);
            sortedSet.addAll(itemset.getItems());
            ensembleFrequentK.add(sortedSet);
        }

        // Etape 2 : Générer les itemsets fréquents pour les niveaux k+1
        while (!ensembleFrequentK.isEmpty()) {
            Set<Itemset> ensembleFrequentKPlusUn = new HashSet<>();

            // Générer les candidats de taille k+1 à partir des itemsets fréquents de taille k
            for (int i = 0; i < ensembleFrequentK.size(); i++) {
                for (int j = i + 1; j < ensembleFrequentK.size(); j++) {
                    SortedSet<BooleanVariable> candidat = Apriori.combine(ensembleFrequentK.get(i), ensembleFrequentK.get(j));

                    // Vérifier la validité du candidat (sous-ensembles fréquents)
                    if (candidat != null && allSubsetsFrequent(candidat, ensembleFrequentK)) {
                        float frequence = frequency(candidat);
                        if (frequence >= frequenceMin) {
                            ensembleFrequentKPlusUn.add(new Itemset(candidat, frequence));
                        }
                    }
                }
            }

            // Ajouter les itemsets fréquents de taille k+1
            itemsetsResultat.addAll(ensembleFrequentKPlusUn);

            // Mise à jour de ensembleFrequentK pour la prochaine itération
            ensembleFrequentK.clear();
            for (Itemset itemset : ensembleFrequentKPlusUn) {
                SortedSet<BooleanVariable> sortedSet = new TreeSet<>(AbstractItemsetMiner.COMPARATOR);
                sortedSet.addAll(itemset.getItems());
                ensembleFrequentK.add(sortedSet);
            }
        }

        return itemsetsResultat;
    }
}
