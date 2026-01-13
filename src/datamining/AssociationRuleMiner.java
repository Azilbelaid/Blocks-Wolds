package datamining;

import modelling.*;
import java.util.*;

public interface AssociationRuleMiner {
    BooleanDatabase getDatabase();

    Set<AssociationRule> extract(float frequenceMin, float confianceMin);
}
