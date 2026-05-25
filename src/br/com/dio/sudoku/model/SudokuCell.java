package br.com.dio.sudoku.model;

public class SudokuCell {

    private final int row;
    private final int col;
    private Integer value;
    private final boolean fixed; // células fixas não podem ser alteradas

    public SudokuCell(int row, int col, Integer value, boolean fixed) {
        this.row = row;
        this.col = col;
        this.value = value;
        this.fixed = fixed;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public Integer getValue() { return value; }
    public boolean isFixed() { return fixed; }

    public void setValue(Integer value) {
        if (fixed) throw new IllegalStateException("Essa célula é fixa e não pode ser alterada!");
        this.value = value;
    }

    public boolean isEmpty() {
        return value == null;
    }
}
