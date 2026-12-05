package day3;

public class Puzzle1 {

    public int solve(char[][] matrix) {
        int result = 0;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                if (matrix[i][j] == '#') {
                    result += countSquares(i, j, matrix);
                }
            }
        }

        return result;
    }

    private int countSquares(int row, int column, char[][] matrix) {

        int count = 0;

        int i = row + 1;
        int j = column + 1;
        while (i < matrix.length && j < matrix.length) {
            if (matrix[row][j] == '#' && matrix[i][column] == '#' && matrix[i][j] == '#') {
                count += 1;
            }
            i++;
            j++;
        }

        return count;
    }

}
