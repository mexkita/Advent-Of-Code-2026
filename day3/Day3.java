import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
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

            // Process each character in the line for puzzle1
            for (int j = 0; j < line.length() - 1; j++) {
                char currentChar = line.charAt(j);
                if (currentChar != '#') {
                    continue; // Skip everything except '#'
                }

                // Check for "straight" squares formed by '#' characters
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

    // Puzzle 2: Solved using codex help. I figured out the logic, but stressed that
    // the time complexity was too high. I asked for help to optimize it, and codex
    // provided this solution way simpler than what I had in mind.
    public static int puzzle2(List<String> input) {
        List<int[]> points = new ArrayList<>();

        for (int row = 0; row < input.size(); row++) {
            for (int col = 0; col < input.get(row).length(); col++) {
                if (input.get(row).charAt(col) == '#') {
                    points.add(new int[] { row, col });
                }
            }
        }

        int squareSideMatches = 0;

        // Treat each pair of '#' cells as a possible side of a square.
        for (int a = 0; a < points.size(); a++) {
            int row1 = points.get(a)[0];
            int col1 = points.get(a)[1];

            for (int b = a + 1; b < points.size(); b++) {
                int row2 = points.get(b)[0];
                int col2 = points.get(b)[1];
                int dr = row2 - row1;
                int dc = col2 - col1;

                // Rotate the side vector 90 degrees in both directions.
                if (isHash(input, row1 - dc, col1 + dr)
                        && isHash(input, row2 - dc, col2 + dr)) {
                    squareSideMatches++;
                }
                if (isHash(input, row1 + dc, col1 - dr)
                        && isHash(input, row2 + dc, col2 - dr)) {
                    squareSideMatches++;
                }
            }
        }

        // Every square is found once from each of its four sides.
        return squareSideMatches / 4;
    }

    private static boolean isHash(List<String> input, int row, int col) {
        return row >= 0 && row < input.size()
                && col >= 0 && col < input.get(row).length()
                && input.get(row).charAt(col) == '#';
    }

}
