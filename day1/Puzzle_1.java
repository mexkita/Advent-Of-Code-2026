import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Puzzle_1 {

    public static void main(String[] args) throws IOException {

        // List<String> input = Files.readAllLines(Path.of("input.txt"));
        List<String> input = Files.readAllLines(Path.of("day1", "input.txt"));

        Map<Integer, Integer> counter = new HashMap<>();

        for (String line : input) {
            Integer key = Integer.parseInt(line);
            Integer value = counter.getOrDefault(key, 0);
            counter.put(key, value + 1);
        }

        List<Integer> top3 = counter.entrySet().stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();

        System.out.println("Top 3 most frequent numbers: " + top3);

        System.out.println("Product of top 3 most frequent numbers: " + top3.stream().reduce(1, (a, b) -> a * b));
    }
}
