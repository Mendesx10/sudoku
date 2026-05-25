package br.com.dio.sudoku.model;

public class SudokuBoard {

    private final SudokuCell[][] cells = new SudokuCell[9][9];

    public SudokuBoard(String[] args) {
        // Inicializa tudo vazio
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                cells[row][col] = new SudokuCell(row, col, null, false);
            }
        }
        // Preenche com os argumentos passados: "col,row;value,fixed"
        for (String arg : args) {
            String[] parts = arg.split(";");
            String[] pos = parts[0].split(",");
            String[] data = parts[1].split(",");
            int col = Integer.parseInt(pos[0]);
            int row = Integer.parseInt(pos[1]);
            int value = Integer.parseInt(data[0]);
            boolean fixed = Boolean.parseBoolean(data[1]);
            cells[row][col] = new SudokuCell(row, col, value, fixed);
        }
    }

    public SudokuCell getCell(int row, int col) {
        return cells[row][col];
    }

    public boolean setCell(int row, int col, int value) {
        SudokuCell cell = cells[row][col];
        if (cell.isFixed()) return false;
        cell.setValue(value);
        return true;
    }

    public boolean clearCell(int row, int col) {
        SudokuCell cell = cells[row][col];
        if (cell.isFixed()) return false;
        cell.setValue(null);
        return true;
    }

    public boolean isValid() {
        // Verifica linhas
        for (int row = 0; row < 9; row++) {
            boolean[] seen = new boolean[10];
            for (int col = 0; col < 9; col++) {
                Integer val = cells[row][col].getValue();
                if (val != null) {
                    if (seen[val]) return false;
                    seen[val] = true;
                }
            }
        }
        // Verifica colunas
        for (int col = 0; col < 9; col++) {
            boolean[] seen = new boolean[10];
            for (int row = 0; row < 9; row++) {
                Integer val = cells[row][col].getValue();
                if (val != null) {
                    if (seen[val]) return false;
                    seen[val] = true;
                }
            }
        }
        // Verifica quadrantes 3x3
        for (int boxRow = 0; boxRow < 3; boxRow++) {
            for (int boxCol = 0; boxCol < 3; boxCol++) {
                boolean[] seen = new boolean[10];
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        Integer val = cells[boxRow * 3 + r][boxCol * 3 + c].getValue();
                        if (val != null) {
                            if (seen[val]) return false;
                            seen[val] = true;
                        }
                    }
                }
            }
        }
        return true;
    }

    public boolean isComplete() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (cells[row][col].isEmpty()) return false;
            }
        }
        return isValid();
    }

    public int countEmpty() {
        int count = 0;
        for (int row = 0; row < 9; row++)
            for (int col = 0; col < 9; col++)
                if (cells[row][col].isEmpty()) count++;
        return count;
    }
}
