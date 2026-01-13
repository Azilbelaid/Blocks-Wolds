package datamining;

import modelling.*;
import java.util.*;

public class BruteForceAssociationRuleMiner extends AbstractAssociationRuleMiner {

    public BruteForceAssociationRuleMiner(BooleanDatabase database) {
        super(database);
    }

    public static Set<Set<BooleanVariable>> allCandidatePremises(Set<BooleanVariable> items) {
        Set<Set<BooleanVariable>> resultat = new HashSet<>(); // l'ensemble des sous-ensembles retournés
        resultat.add(new HashSet<>()); // Initialise avec l'ensemble vide { {}}
        for (BooleanVariable item : items) { // Utilisation de 'item' ici
            Set<Set<BooleanVariable>> nouveauxSousEnsembles = new HashSet<>();

            // Pour chaque sous-ensemble déjà dans resultat, crée un nouveau sous-ensemble
            // avec l'élément ajouté
            for (Set<BooleanVariable> sousEnsemble : resultat) {
                Set<BooleanVariable> nouveauSousEnsemble = new HashSet<>(sousEnsemble);
                nouveauSousEnsemble.add(item); // Utilisation de 'item' ici
                nouveauxSousEnsembles.add(nouveauSousEnsemble);
            }
            resultat.addAll(nouveauxSousEnsembles); // Ajoute les nouveaux sous-ensembles générés
        }
        // Retire l'ensemble vide et l'ensemble complet
        resultat.remove(Collections.emptySet());
        resultat.remove(items);
        return resultat;
    }

    public Set<AssociationRule> extract(float frequenceMin, float confianceMin) {
        Set<AssociationRule> reglesAssociation = new HashSet<>(); // Ensemble des règles d'association à retourner
        Apriori apriori = new Apriori(super.database);
        Set<Itemset> itemsetsFrequent = apriori.extract(frequenceMin);

        for (Itemset itemset : itemsetsFrequent) {
            Set<BooleanVariable> items = itemset.getItems();
            Set<Set<BooleanVariable>> premissesCandidates = allCandidatePremises(items);

            for (Set<BooleanVariable> premisse : premissesCandidates) {
                Set<BooleanVariable> conclusion = new HashSet<>(items);
                conclusion.removeAll(premisse);
                if (!conclusion.isEmpty()) { // Vérifier que la conclusion n'est pas vide
                    // Calculer la fréquence et la confiance
                    float frequence = frequency(items, itemsetsFrequent);
                    float confiance = confidence(premisse, conclusion, itemsetsFrequent);

                    // Vérifier si la fréquence et la confiance dépassent les seuils
                    if (frequence >= frequenceMin && confiance >= confianceMin) {
                        // Créer une nouvelle règle d'association
                        AssociationRule regle = new AssociationRule(premisse, conclusion, frequence, confiance);
                        reglesAssociation.add(regle); // Ajouter à l'ensemble des règles
                    }
                }
            }

        }
        return reglesAssociation;
    }

}
