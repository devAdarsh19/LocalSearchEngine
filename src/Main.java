import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {
        SearchEngine searchEngine = new SearchEngine(new FileParser(), new InvertedIndex());
        Scanner scanner = new Scanner(System.in);

        String file1 = "D:\\Java\\FileSearchEngineApp\\resources\\file1";
        String file2 = "D:\\Java\\FileSearchEngineApp\\resources\\file2";
        String file3 = "D:\\Java\\FileSearchEngineApp\\resources\\file3";

        List<String> fileList = List.of(file1, file2, file3);
        for (String filename: fileList) {
            try {
                searchEngine.indexDocument(filename);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }


        while (true) {
            System.out.print("Search for any word: ");
            String word = scanner.nextLine();

            if (word.equals("exit")) break;

//            var results = searchEngine.search(word);
            var results = searchEngine.rankedSearch(word);
            printResult(results);
        }
    }

    public static void printResult(List<Map.Entry<String, List<Integer>>> results) {
        if (results.isEmpty()) {
            System.out.println("No results found. Try again");
            return;
        }
        for (Map.Entry<String, List<Integer>> entry: results) {
            String filename = entry.getKey();
            List<Integer> indices = entry.getValue();

            var finalIndices = indices.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));

            System.out.printf("File: %s (frequency: %d)\n", filename, indices.size());
            System.out.printf("Indices : %s\n", finalIndices);
        }
    }
}