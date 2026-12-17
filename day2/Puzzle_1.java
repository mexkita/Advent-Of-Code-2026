import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Puzzle_1 {

    public static void main(String[] args) throws IOException {

        // Input is one line of characters
        char[] input = (Files.readAllLines(Path.of("input.txt")).get(0)).toCharArray();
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

        System.out.println("The robot traveled a total of " + distance + " distance units.");
    }
}
