import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FileParser {
    public List<String> parseFile(String path) throws IOException {
        List<String> lines = Files.readAllLines(Path.of(path));
        List<String> words = new ArrayList<>();

        for (String line: lines) {
            for (String word: line.split("\\s+")) {
                String cleanedWord = word.toLowerCase().replaceAll("[^a-z0-9]", "");
                if (!cleanedWord.isEmpty()) {
                    words.add(cleanedWord);
                }
            }
        }

        return words;
    }
}
