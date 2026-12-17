import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day2 {

    public static void main(String[] args) throws IOException {

        // Input is one line of characters, thus only position 0 of the list is used to
        // get the input
        char[] input = (Files.readAllLines(Path.of("input.txt")).get(0)).toCharArray();

        System.out.print("\nPuzzle 1: " + puzzle1(input));
        System.out.println("\nPuzzle 2: " + puzzle2(input) + "\n");

    }

    public static String puzzle1(char[] input) throws IOException {

        char[] mapping = { 'r', 'o', 'y', 'g', 'b', 'v' };

        // mappingPosition starts at 1 because robot cannot stand on the first color, it
        // must move to the next one
        int inputPosition = 0, mappingPosition = 1, distance = 0;
        boolean found = false;
        char currentInputChar;

        while (inputPosition < input.length) {

            // Save currentInputChar to avoid calling input[inputPosition] multiple times
            currentInputChar = input[inputPosition];

            // Search for the currentInputChar in the mapping array
            while (!found) {
                for (int i = mappingPosition; i < mapping.length; i++) {
                    if (currentInputChar == mapping[i]) {
                        found = true;
                        mappingPosition = i + 1;
                        distance++;
                        break;
                    }
                    distance++;
                }
                if (!found)
                    mappingPosition = 0;
            }
            found = false;
            inputPosition++;
        }

        return "The robot traveled a total of " + distance + " distance units.";
    }

    public static String puzzle2(char[] input) throws IOException {

        String order = "rvbgyo";
        int[] counts = new int[order.length()];

        for (char c : input) {
            int index = order.indexOf(c);
            if (index < 0) {
                throw new IllegalArgumentException("Unexpected character: " + c);
            }
            counts[index]++;
        }

        StringBuilder rearranged = new StringBuilder(input.length);
        for (int i = 0; i < order.length(); i++) {
            rearranged.append(String.valueOf(order.charAt(i)).repeat(counts[i]));
        }

        return puzzle1(rearranged.toString().toCharArray());
    }
}
