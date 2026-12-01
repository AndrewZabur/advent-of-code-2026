package day1;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Runner {

    static void main() throws IOException {

        Path path = Path.of("/Users/andrewzabur/projects/advent-of-code-2026/src/main/resources/day1-puzzle1.txt");

        List<Integer> input = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                input.add(Integer.valueOf(line));
            }
        }

        Puzzle1 puzzle1 = new Puzzle1();
        System.out.println(puzzle1.solve(input));

        Puzzle2 puzzle2 = new Puzzle2();
        System.out.println(puzzle2.solve(input));
    }

}
