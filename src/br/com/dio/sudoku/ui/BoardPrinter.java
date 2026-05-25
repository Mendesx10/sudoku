package br.com.dio.sudoku.ui;

import br.com.dio.sudoku.model.SudokuBoard;
import br.com.dio.sudoku.model.SudokuCell;

public class BoardPrinter {

    public static void print(SudokuBoard board) {
        System.out.println();
        System.out.println("    1   2   3   4   5   6   7   8   9");
        System.out.println("  +───────────+───────────+───────────+");
        for (int row = 0; row < 9; row++) {
            System.out.printf("%d |", row + 1);
            for (int col = 0; col < 9; col++) {
                SudokuCell cell = board.getCell(row, col);
                String val = cell.isEmpty() ? " . " : String.format(" %d ", cell.getValue());
                // Destaca células fixas com colchetes
                if (!cell.isEmpty() && cell.isFixed()) {
                    val = String.format("[%d]", cell.getValue());
                }
                System.out.print(val);
                if (col == 2 || col == 5) System.out.print("|");
            }
            System.out.println("|");
            if (row == 2 || row == 5) {
                System.out.println("  +───────────+───────────+───────────+");
            }
        }
        System.out.println("  +───────────+───────────+───────────+");
        System.out.println("  [N] = número fixo   .  = célula vazia");
        System.out.println();
    }
}
