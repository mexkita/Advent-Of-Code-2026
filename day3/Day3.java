import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Day3 {

    public static void main(String[] args) throws IOException {

        List<String> input = Files.readAllLines(Path.of("input.txt"));

        System.out.println("\nPuzzle 1 result: " + puzzle1(input));

        System.out.println("Puzzle 2 result: " + puzzle2(input) + "\n");

    }

    public static int puzzle1(List<String> input) {

        int squaresCount = 0;

        // Process each line of input for puzzle1
        for (int i = 0; i < input.size() - 1; i++) {
            String line = input.get(i);
            for (int j = 0; j < line.length() - 1; j++) {
                char currentChar = line.charAt(j);
                if (currentChar != '#') {
                    continue; // Skip everything except '#'
                }

                for (int k = 1; k + j < line.length() && i + k < input.size(); k++) {
                    if (line.charAt(j + k) == '#'
                            && input.get(i + k).charAt(j) == '#'
                            && input.get(i + k).charAt(j + k) == '#') {
                        squaresCount++;
                    }
                }
            }

        }
        return squaresCount;
    }

    public static int puzzle2(List<String> input) {
        // Implementation for puzzle2
        return 0;
    }

}
