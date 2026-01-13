package modelling;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        Variable france = new Variable("France", Set.of("blue","vert","rouge"));
        Variable italie = new Variable("Italie", Set.of("blue","vert","rouge"));
        Variable espagne = new Variable("Espagne", Set.of("blue","vert","rouge"));


        DifferenceConstraint diff = new DifferenceConstraint(france , espagne);

        Map<Variable, Object> assignation1 = new HashMap<>();
        assignation1.put(france, "rouge");
        assignation1.put(espagne, "vert");

        Map<Variable, Object> assignation2 = new HashMap<>();
        assignation2.put(france, "vert");
        assignation2.put(espagne, "vert");

        Map<Variable, Object> assignation3 = new HashMap<>();
        assignation3.put(france, "noir");//On verifier juste si les deux valeir sont different, on vérifier pas si elle appartient à l'ensemble 
        assignation3.put(espagne, "rouge");

        List<Map<Variable, Object>> assignations = List.of(assignation1, assignation2, assignation3);

        for (Map<Variable, Object> assignation : assignations) {
            boolean resultat = diff.isSatisfiedBy(assignation);
            System.out.printf("Assignation : "+assignation+" | Résultat : " +resultat+"\n\n");
        }

        // Implication
        Variable A = new Variable("A", Set.of(1, 2, 3));
        Variable B = new Variable("B", Set.of(1, 2, 3));

        Implication impl = new Implication(A, Set.of(1, 2), B, Set.of(2, 3));

        Map<Variable, Object> t1 = Map.of(A, 1, B, 2);
        Map<Variable, Object> t2 = Map.of(A, 1, B, 1);
        Map<Variable, Object> t3 = Map.of(A, 3, B, 1);

        System.out.println("=== Test Implication ===\n");

        for (Map<Variable, Object> t : List.of(t1, t2, t3)) {
            boolean res = impl.isSatisfiedBy(t);
            System.out.printf("Assignation : "+t+" | Résultat : " +res+"\n\n");
        }

        //UnaryConstraint
        UnaryConstraint unary = new UnaryConstraint(espagne, Set.of("vert"));

        Map<Variable, Object> u1 = Map.of(espagne, "vert");
        Map<Variable, Object> u2 = Map.of(espagne, "rouge");
        Map<Variable, Object> u3 = Map.of(espagne, "blue");

        System.out.println("=== Test UnaryConstraint ===\n");

        for (Map<Variable, Object> u : List.of(u1, u2, u3)) {
            boolean resul = unary.isSatisfiedBy(u);
            System.out.printf("Assignation : "+u+" | Résultat : " +resul+"\n\n");
        }
    }
}
