import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SearchEngine {
    private final FileParser fileParser;
    private final InvertedIndex invertedIndex;

    public SearchEngine(FileParser parser, InvertedIndex index) {
        this.fileParser = parser;
        this.invertedIndex = index;
    }

    public void indexDocument(String filename) throws IOException {
        List<String> words = fileParser.parseFile(filename);
        invertedIndex.addDocument(filename, words);
    }

    public Map<String, List<Integer>> search(String word) {
//        return invertedIndex.search(word);
        return invertedIndex.search(word);
    }

    public List<Map.Entry<String, List<Integer>>> rankedSearch(String word) {
        Map<String, List<Integer>> results = search(word);

        return results.entrySet().stream()
                .sorted(Comparator.comparingInt((Map.Entry<String, List<Integer>> entry) -> entry.getValue().size()).reversed())
                .collect(Collectors.toList());

    }
}
