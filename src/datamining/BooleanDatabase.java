package datamining;

import modelling.*;
import java.util.*;

public class BooleanDatabase {
    private Set<BooleanVariable> items; // Ensemble des items (variables booléennes)
    private List<Set<BooleanVariable>> transactions; // Liste des transactions

    
    public BooleanDatabase(Set<BooleanVariable> items) {
        this.items = items;
        this.transactions = new ArrayList<>(); 
    }

    public void add(Set<BooleanVariable> transaction) {
        transactions.add(transaction);
    }

    // les accesseurs
    public Set<BooleanVariable> getItems() {
        return items;
    }

    public List<Set<BooleanVariable>> getTransactions() {
        return transactions;
    }
}
