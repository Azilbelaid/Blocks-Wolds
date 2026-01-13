package datamining;

import modelling.*;
import java.util.*;

public interface ItemsetMiner {
    BooleanDatabase getDatabase();

    Set<Itemset> extract(float frequenceMinimale);

}
