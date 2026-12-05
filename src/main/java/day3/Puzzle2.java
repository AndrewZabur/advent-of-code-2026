package day3;

import java.util.Objects;

public class Puzzle2 {

    public int solve(char[][] matrix) {
        int result = 0;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                if (matrix[i][j] == '#') {
                    result += countSquares(new Point(i, j), matrix);
                }
            }
        }

        return result;
    }

    private int countSquares(Point upperLeft, char[][] matrix) {
        int count = 0;

        for (int i = upperLeft.x + 1; i < matrix.length; i++) {
            for (int j = 0; j <= upperLeft.y; j++) {
                if (matrix[i][j] == '#') {
                    Point downLeft = new Point(i, j);

                    Point rotationPoint = new Point(-1 * (downLeft.y - upperLeft.y), downLeft.x - upperLeft.x);

                    Point upperRight = new Point(upperLeft.x + rotationPoint.x, upperLeft.y + rotationPoint.y);
                    Point downRight = new Point(downLeft.x + rotationPoint.x, downLeft.y + rotationPoint.y);

                    if (upperRight.x < matrix.length && upperRight.y < matrix.length && matrix[upperRight.x][upperRight.y] == '#'
                            && downRight.x < matrix.length && downRight.y < matrix.length && matrix[downRight.x][downRight.y] == '#') {
                        count += 1;
                    }
                }
            }
        }

        return count;
    }


    static class Point {
        private int x;
        private int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

        @Override
        public int hashCode() {
            return Objects.hash(x, y);
        }
    }
}
