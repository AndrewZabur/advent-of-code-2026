package day4;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Runner {

    static void main() throws IOException {
        Path path = Path.of("/Users/andrewzabur/projects/advent-of-code-2026/src/main/resources/day4-puzzle.txt");

        List<String> input1 = new ArrayList<>();
        StringBuilder input2 = new StringBuilder();
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                input1.add(line);
                input2.append(line);
            }
        }

        Puzzle1 puzzle1 = new Puzzle1();
        System.out.println(puzzle1.solve(input1));
        System.out.println(puzzle1.solve(List.of(input2.toString())));
    }

}
