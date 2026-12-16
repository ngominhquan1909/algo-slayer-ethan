package dsa.algorithms.backtracking;

import java.util.ArrayList;
import java.util.List;

public class NQueens {

    public static List<List<String>> solve(int n) {
        List<List<String>> solutions = new ArrayList<>();
        int[] columns = new int[n];
        backtrack(0, n, columns, solutions);
        return solutions;
    }

    private static void backtrack(int row, int n, int[] columns, List<List<String>> solutions) {
        if (row == n) {
            solutions.add(buildBoard(columns, n));
            return;
        }

        for (int col = 0; col < n; col++) {
            if (isSafe(columns, row, col)) {
                columns[row] = col;
                backtrack(row + 1, n, columns, solutions);
            }
        }
    }

    private static boolean isSafe(int[] columns, int row, int col) {
        for (int previousRow = 0; previousRow < row; previousRow++) {
            int previousCol = columns[previousRow];

            if (previousCol == col || Math.abs(previousCol - col) == row - previousRow) {
                return false;
            }
        }
        return true;
    }

    private static List<String> buildBoard(int[] columns, int n) {
        List<String> board = new ArrayList<>();

        for (int row = 0; row < n; row++) {
            StringBuilder line = new StringBuilder();
            for (int col = 0; col < n; col++) {
                line.append(columns[row] == col ? 'Q' : '.');
            }
            board.add(line.toString());
        }
        return board;
    }

    public static void main(String[] args) {
        List<List<String>> solutions = solve(4);

        System.out.println("Number of solutions for 4-Queens: " + solutions.size());
        for (String line : solutions.get(0)) {
            System.out.println(line);
        }
    }
}
