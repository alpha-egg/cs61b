package main;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** A directed graph whose vertices are synset ids. */
public class Graph {
    private final Map<Integer, Set<Integer>> neighbors = new HashMap<>();

    public void createNode(int id) {
        neighbors.putIfAbsent(id, new HashSet<>());
    }

    public void addEdge(int from, int to) {
        createNode(from);
        createNode(to);
        neighbors.get(from).add(to);
    }

    public Set<Integer> neighbors(int id) {
        Set<Integer> adj = neighbors.get(id);
        if (adj == null) {
            return new HashSet<>();
        }
        return adj;
    }

    public boolean contains(int id) {
        return neighbors.containsKey(id);
    }
}
