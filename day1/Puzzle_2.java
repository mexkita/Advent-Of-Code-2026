import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Puzzle_2 {

    public static void main(String[] args) throws IOException {

        // Read input, store in a list
        List<String> input = Files.readAllLines(Path.of("input.txt"));

        // Save the frequency of each number in a map, key is the number, value is the
        // frequency
        Map<Integer, Integer> counter = new HashMap<>();

        // Count the frequency of each number in the input
        for (String line : input) {
            Integer key = Integer.parseInt(line);
            Integer value = counter.getOrDefault(key, 0);
            counter.put(key, value + 1);
        }

        // Get the top 3 least frequent numbers
        List<Integer> top3 = counter.entrySet().stream()
                .sorted((e1, e2) -> e1.getValue().compareTo(e2.getValue()))
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();

        System.out.println("Top 3 least frequent numbers: " + top3);

        System.out.println("Product of top 3 least frequent numbers: " + top3.stream().reduce(1, (a, b) -> a * b));
    }
}
