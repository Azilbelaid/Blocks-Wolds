package datamining;

import modelling.*;
import java.util.*;

public abstract class AbstractItemsetMiner implements ItemsetMiner {
    private BooleanDatabase database;
    public static final Comparator<BooleanVariable> COMPARATOR = (var1, var2) -> var1.getName()
            .compareTo(var2.getName());

    // Constructeur prenant une base de données comme argument
    public AbstractItemsetMiner(BooleanDatabase database) {
        this.database = database;
    }

    public float frequency(Set<BooleanVariable> items) {
        float countTransaction = 0;
        for (Set<BooleanVariable> transaction : database.getTransactions()) {
            if (transaction.containsAll(items)) {
                countTransaction++; // Compter les transactions qui contiennent tous les items
            }
        }
        return countTransaction / database.getTransactions().size();
    }

    @Override
    public abstract Set<Itemset> extract(float minFrequency);

    @Override
    public BooleanDatabase getDatabase() {
        return this.database;
    }
}
