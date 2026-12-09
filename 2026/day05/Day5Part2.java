import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

class Day5Part2 {
	public static void main(String[] args) throws IOException {
		if (args.length != 1) {
			System.err.println("Provide exactly one input filename");
			return;
		}

		List<String> inputLines = Files.readAllLines(Path.of(args[0]));
	}
}
