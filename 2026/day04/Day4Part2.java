import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class Day4Part2 {
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Provide exactly one input filename");
            return;
        }

        StringBuilder barcode = new StringBuilder();
        for (String line : Files.readAllLines(Path.of(args[0]))) {
            barcode.append(line);
        }

        System.out.println("Minimum instructions: " + minimumInstructions(barcode.toString()));
    }

    private static int minimumInstructions(String barcode) {
        for (int period = 1; period <= barcode.length(); period++) {
            char[] instruction = new char[period];
            boolean works = true;

            for (int i = 0; i < barcode.length(); i++) {
                char color = barcode.charAt(i);
                if (color == '?') {
                    continue;
                }
                if ("roygbv".indexOf(color) == -1) {
                    throw new IllegalArgumentException("Invalid character in barcode: " + color);
                }

                int slot = i % period;
                if (instruction[slot] != '\0' && instruction[slot] != color) {
                    works = false;
                    break;
                }
                instruction[slot] = color;
            }

            if (works) {
                return period;
            }
        }

        return barcode.length();
    }
}
