package br.com.dio.sudoku.ui;

import br.com.dio.sudoku.model.SudokuBoard;
import br.com.dio.sudoku.service.SudokuService;

import java.util.Scanner;

public class SudokuMenu {

    private final SudokuService service;
    private final Scanner scanner = new Scanner(System.in);

    public SudokuMenu(SudokuService service) {
        this.service = service;
    }

    public void execute() {
        System.out.println("╔══════════════════════════════╗");
        System.out.println("║       SUDOKU — DIO           ║");
        System.out.println("╚══════════════════════════════╝");

        while (!service.isGameOver()) {
            BoardPrinter.print(service.getBoard());
            System.out.printf("Células vazias restantes: %d%n%n", service.countEmpty());
            System.out.println("1 - Inserir número");
            System.out.println("2 - Apagar número");
            System.out.println("3 - Verificar tabuleiro");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1" -> insertNumber();
                case "2" -> clearNumber();
                case "3" -> checkBoard();
                case "0" -> {
                    System.out.println("Saindo... Até logo!");
                    return;
                }
                default -> System.out.println("Opção inválida!");
            }
        }

        BoardPrinter.print(service.getBoard());
        System.out.println("🎉 Parabéns! Você completou o Sudoku!");
    }

    private void insertNumber() {
        try {
            System.out.print("Linha (1-9): ");
            int row = Integer.parseInt(scanner.nextLine().trim()) - 1;
            System.out.print("Coluna (1-9): ");
            int col = Integer.parseInt(scanner.nextLine().trim()) - 1;
            System.out.print("Valor (1-9): ");
            int val = Integer.parseInt(scanner.nextLine().trim());

            if (service.insertNumber(row, col, val)) {
                System.out.println("✔ Número inserido com sucesso!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida! Digite apenas números.");
        }
    }

    private void clearNumber() {
        try {
            System.out.print("Linha (1-9): ");
            int row = Integer.parseInt(scanner.nextLine().trim()) - 1;
            System.out.print("Coluna (1-9): ");
            int col = Integer.parseInt(scanner.nextLine().trim()) - 1;

            if (service.clearNumber(row, col)) {
                System.out.println("✔ Célula apagada.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida!");
        }
    }

    private void checkBoard() {
        SudokuBoard board = service.getBoard();
        if (board.isValid()) {
            System.out.println("✔ Tabuleiro válido! Continue assim.");
        } else {
            System.out.println("✘ Há conflitos no tabuleiro!");
        }
    }
}
