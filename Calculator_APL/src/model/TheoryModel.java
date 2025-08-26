package model;

import java.util.HashSet;
import java.util.Set;

public class TheoryModel {

    public Set<String> union(Set<String> setA, Set<String> setB) {
        Set<String> result = new HashSet<>(setA);
        result.addAll(setB);
        return result;
    }

    public Set<String> intersection(Set<String> setA, Set<String> setB) {
        Set<String> result = new HashSet<>(setA);
        result.retainAll(setB);
        return result;
    }

    public Set<String> difference(Set<String> setA, Set<String> setB) {
        Set<String> result = new HashSet<>(setA);
        result.removeAll(setB);
        return result;
    }

    public Set<String> parseSet(String input) {
        Set<String> set = new HashSet<>();
        String[] elements = input.split(",");
        for (String element : elements) {
            set.add(element.trim());
        }
        return set;
    }
}
