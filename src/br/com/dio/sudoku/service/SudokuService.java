package br.com.dio.sudoku.service;

import br.com.dio.sudoku.model.SudokuBoard;

public class SudokuService {

    private final SudokuBoard board;

    public SudokuService(SudokuBoard board) {
        this.board = board;
    }

    public boolean insertNumber(int row, int col, int value) {
        if (row < 0 || row > 8 || col < 0 || col > 8) {
            System.out.println("Posição inválida! Use valores entre 1 e 9.");
            return false;
        }
        if (value < 1 || value > 9) {
            System.out.println("Valor inválido! Use números entre 1 e 9.");
            return false;
        }
        if (board.getCell(row, col).isFixed()) {
            System.out.println("Essa célula é fixa e não pode ser alterada!");
            return false;
        }
        board.setCell(row, col, value);
        if (!board.isValid()) {
            board.clearCell(row, col);
            System.out.println("Valor inválido! Conflito de regras do Sudoku.");
            return false;
        }
        return true;
    }

    public boolean clearNumber(int row, int col) {
        if (board.getCell(row, col).isFixed()) {
            System.out.println("Essa célula é fixa e não pode ser apagada!");
            return false;
        }
        return board.clearCell(row, col);
    }

    public boolean isGameOver() {
        return board.isComplete();
    }

    public int countEmpty() {
        return board.countEmpty();
    }

    public SudokuBoard getBoard() {
        return board;
    }
}
