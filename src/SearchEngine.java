import java.io.IOException;
import java.util.List;
import java.util.Map;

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
        return invertedIndex.search(word);
    }


}
