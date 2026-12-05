package day3;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Runner {

    private static final char[][] matrix0 = {
            {'#', '.', '#', '#', '#'},
            {'.', '#', '#', '.', '#'},
            {'#', '#', '.', '#', '#'},
            {'.', '#', '.', '#', '.'},
            {'.', '#', '#', '.', '#'}
    };

    private static final char[][] matrix1 = {
            {'#', '.', '.', '.', '#'},
            {'.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.'},
            {'#', '.', '.', '.', '#'}
    };

    private static final char[][] matrix2 = {
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', '#', '#', '#', '#', '#', '#'}
    };

    private static final char[][] matrix3 = {
            {'.', '.', '.', '.', '#', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.'},
            {'#', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '.', '.', '.', '.', '#'},
            {'.', '.', '.', '.', '.', '.', '.'},
            {'.', '.', '#', '.', '.', '.', '.'}
    };

    private static final char[][] matrix4 = {
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', '#', '#', '#', '#', '#', '#'},
            {'#', '#', '#', '#', '#', '#', '#'}
    };

    static void main() throws IOException {
        Path path = Path.of("/Users/andrewzabur/projects/advent-of-code-2026/src/main/resources/day3-puzzle.txt");

        List<String> input = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                input.add(line);
            }
        }

        char[][] matrix = new char[input.size()][input.size()];
        for (int i = 0; i < input.size(); i++) {
            for (int j = 0; j < input.size(); j++) {
                matrix[i][j] = input.get(i).charAt(j);
            }
        }


        Puzzle1 puzzle1 = new Puzzle1();
        System.out.println(puzzle1.solve(matrix));

        Puzzle2 puzzle2 = new Puzzle2();
        System.out.println(puzzle2.solve(matrix));
    }
}
