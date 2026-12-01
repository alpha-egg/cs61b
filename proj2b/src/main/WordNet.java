package main;

import edu.princeton.cs.algs4.In;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Reads the WordNet files and answers word level queries about the synset graph. */
public class WordNet {
    private final Map<Integer, List<String>> synsetWords = new HashMap<>();
    private final Map<String, List<Integer>> wordSynsets = new HashMap<>();
    private final Graph graph = new Graph();

    public WordNet(String synsetsFilename, String hyponymsFilename) {
        readSynsets(synsetsFilename);
        readHyponyms(hyponymsFilename);
    }

    private void readSynsets(String filename) {
        In in = new In(filename);
        while (in.hasNextLine()) {
            String line = in.readLine();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split(",");
            int id = Integer.parseInt(parts[0]);
            List<String> words = Arrays.asList(parts[1].split(" "));
            synsetWords.put(id, words);
            graph.createNode(id);
            for (String word : words) {
                wordSynsets.computeIfAbsent(word, k -> new ArrayList<>()).add(id);
            }
        }
    }

    private void readHyponyms(String filename) {
        In in = new In(filename);
        while (in.hasNextLine()) {
            String line = in.readLine();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split(",");
            int hypernym = Integer.parseInt(parts[0]);
            for (int i = 1; i < parts.length; i += 1) {
                graph.addEdge(hypernym, Integer.parseInt(parts[i]));
            }
        }
    }

    /** Returns every word in every synset reachable from the synsets holding WORD,
     *  including the words of those synsets themselves. */
    public Set<String> hyponyms(String word) {
        Set<String> result = new HashSet<>();
        List<Integer> start = wordSynsets.get(word);
        if (start == null) {
            return result;
        }

        Set<Integer> visited = new HashSet<>();
        Deque<Integer> stack = new ArrayDeque<>(start);
        while (!stack.isEmpty()) {
            int id = stack.pop();
            if (!visited.add(id)) {
                continue;
            }
            result.addAll(synsetWords.get(id));
            stack.addAll(graph.neighbors(id));
        }
        return result;
    }
}
