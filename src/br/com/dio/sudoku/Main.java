package br.com.dio.sudoku;

import br.com.dio.sudoku.model.SudokuBoard;
import br.com.dio.sudoku.service.SudokuService;
import br.com.dio.sudoku.ui.SudokuMenu;

public class Main {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Erro: passe os argumentos do tabuleiro ao executar.");
            System.out.println("Exemplo: java Main \"0,0;4,false\" \"1,0;7,false\" ...");
            return;
        }

        SudokuBoard board = new SudokuBoard(args);
        SudokuService service = new SudokuService(board);
        new SudokuMenu(service).execute();
    }
}
