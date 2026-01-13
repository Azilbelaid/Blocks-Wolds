package blocksworld;

import java.util.*;
import modelling.BooleanVariable;
import datamining.*;
import bwgeneratordemo.Demo;

public class MainDataMining {

    public static void main(String[] args) {

        int nb = 5;
        int np = 5;
        int nInstances = 10000;

        float minFreq = 2f / 3f;
        float minConf = 0.95f;

        Random random = new Random();

        BlocsDataBase encoder = new BlocsDataBase(nb, np);
        encoder.creerVariables();

        Set<BooleanVariable> allVars = encoder.getAllBooleanVariables();
        BooleanDatabase db = new BooleanDatabase(allVars);

        System.out.println("Génération de " + nInstances + " états...");
        for (int i = 0; i < nInstances; i++) {
            List<List<Integer>> state = Demo.getState(random);
            Set<BooleanVariable> instance = encoder.extraitreBoolVariable(state);
            db.add(instance);
        }

        System.out.println("Base générée. Nombre d'instances : " + db.getTransactions().size());
        System.out.println("Nombre de variables booléennes : " + allVars.size());

        // Extraction des motifs fréquents avec Apriori
        Apriori apriori = new Apriori(db);
        Set<Itemset> frequentItemsets = apriori.extract(minFreq);

        System.out.println("\n=== Motifs fréquents (minfr = " + minFreq + ") ===");
        System.out.println("---------------------------------------------------");
        for (Itemset itemset : frequentItemsets) {
            System.out.print("Items: ");
            itemset.getItems().forEach(item -> System.out.print(item.getName() + " "));
            System.out.println("-> Fréquence: " + itemset.getFrequency());
        }

        // Extraction des règles d'association
        BruteForceAssociationRuleMiner miner = new BruteForceAssociationRuleMiner(db);
        Set<AssociationRule> rules = miner.extract(minFreq, minConf);

        System.out.println("\n=== Règles d'association (minfr = " + minFreq
                           + ", minconf = " + minConf + ") ===");
        System.out.println("---------------------------------------------------");
        for (AssociationRule rule : rules) {
            System.out.println("Premisse : " + rule.getPremise());
            System.out.println("Conclusion : " + rule.getConclusion());
            System.out.println("Fréquence : " + rule.getFrequency() + " | Confiance : " + rule.getConfidence());
            System.out.println("---------------------------------------------------");
        }
    }
}
