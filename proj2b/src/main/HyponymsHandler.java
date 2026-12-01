package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;
import ngrams.NGramMap;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class HyponymsHandler extends NgordnetQueryHandler {
    private final NGramMap map;
    private final WordNet wordnet;

    public HyponymsHandler(NGramMap map, WordNet wordnet) {
        this.map = map;
        this.wordnet = wordnet;
    }

    @Override
    public String handle(NgordnetQuery q) {
        Set<String> common = null;
        for (String word : q.words()) {
            Set<String> hyponyms = wordnet.hyponyms(word);
            if (common == null) {
                common = new HashSet<>(hyponyms);
            } else {
                common.retainAll(hyponyms);
            }
        }

        List<String> answer = new ArrayList<>();
        if (common != null) {
            if (q.k() == 0) {
                answer.addAll(common);
            } else {
                answer.addAll(mostCommon(common, q.startYear(), q.endYear(), q.k()));
            }
        }
        Collections.sort(answer);
        return "[" + String.join(", ", answer) + "]";
    }

    private List<String> mostCommon(Set<String> words, int startYear, int endYear, int k) {
        Map<String, Double> counts = new HashMap<>();
        for (String word : words) {
            double total = 0;
            for (double count : map.countHistory(word, startYear, endYear).data()) {
                total += count;
            }
            if (total > 0) {
                counts.put(word, total);
            }
        }

        List<String> ranked = new ArrayList<>(counts.keySet());
        ranked.sort((a, b) -> {
            int byCount = Double.compare(counts.get(b), counts.get(a));
            if (byCount != 0) {
                return byCount;
            }
            return a.compareTo(b);
        });

        return ranked.size() <= k ? ranked : ranked.subList(0, k);
    }
}
