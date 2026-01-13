package datamining;

import modelling.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Création de quelques variables booléennes représentant les items
        BooleanVariable B = new BooleanVariable("B");
        BooleanVariable C = new BooleanVariable("C");
        BooleanVariable D = new BooleanVariable("D");
        BooleanVariable E = new BooleanVariable("E");
        BooleanVariable A = new BooleanVariable("A");

        // Création de la base de données avec ces items
        Set<BooleanVariable> items = new HashSet<>(Arrays.asList(A, B, C, D, E));
        BooleanDatabase database = new BooleanDatabase(items);

        // Ajout des transactions à la base de données
        database.add(new HashSet<>(Arrays.asList(C, D)));        // t1
        database.add(new HashSet<>(Arrays.asList(B, C, E)));     // t2
        database.add(new HashSet<>(Arrays.asList(A, B, C, D, E)));// t3
        database.add(new HashSet<>(Arrays.asList(B, E)));        // t4

        // Test d'Apriori avec une fréquence minimale de 0.5
        Apriori apriori = new Apriori(database);
        Set<Itemset> frequentItemsets = apriori.extract(0.5f);  // minfr = 2, 50% des transactions

        // Affichage des itemsets fréquents
        System.out.println("=== Itemsets fréquents (minfr = 0.5) ===");
        for (Itemset itemset : frequentItemsets) {
            System.out.println(itemset.getItems() + " -> fréquence = " + itemset.getFrequency());
        }

        // Test des règles d'association
        // Extraction des règles d'association avec une fréquence minimale de 0.5 et une confiance minimale de 0.7
        BruteForceAssociationRuleMiner ruleMiner = new BruteForceAssociationRuleMiner(database);
        Set<AssociationRule> associationRules = ruleMiner.extract(0.5f, 0.7f); 

        // Affichage des règles d'association
        System.out.println("\n=== Règles d'association (minfr = 0.5, minconf = 0.7) ===");
        for (AssociationRule rule : associationRules) {
            System.out.println("Premisse: " + rule.getPremise() +
                               " -> Conclusion: " + rule.getConclusion() +
                               " -> Fréquence = " + rule.getFrequency() +
                               " -> Confiance = " + rule.getConfidence());
        }
    }
}
