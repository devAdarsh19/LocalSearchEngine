import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class InvertedIndex {
    Map<String, Map<String, List<Integer>>> index = new HashMap<>();
    public void addDocument(String filename, List<String> words) {
        for (int i = 0; i < words.size(); i++) {
            String word = words.get(i);
            index.computeIfAbsent(word, k -> new HashMap<String, List<Integer>>())
                    .computeIfAbsent(filename, k -> new ArrayList<>())
                    .add(i);
        }
    }

    public Map<String, List<Integer>> search(String word) {
        return index.getOrDefault(word, new HashMap<>());
    }

    public List<Map.Entry<String, List<Integer>>> rankedSearch(String word) {
        Map<String, List<Integer>> results = search(word);

        return results.entrySet().stream()
                .sorted(Comparator.comparingInt((Map.Entry<String, List<Integer>> entry) -> entry.getValue().size()).reversed())
                .collect(Collectors.toList());

    }
}
