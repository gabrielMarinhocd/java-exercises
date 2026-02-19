package gabrielmsantos.com.br.sudoku;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Board board = new Board(args);

        int option;

        do {

            System.out.println("\n===== MENU SUDOKU =====");
            System.out.println("1 - Iniciar novo jogo");
            System.out.println("2 - Preview");
            System.out.println("3 - Adicionar número");
            System.out.println("4 - Remover número");
            System.out.println("5 - Exibir Tabuleiro");
            System.out.println("6 - Verificar status do jogo");
            System.out.println("7 - Limpar jogo");
            System.out.println("8 - Finalizar jogo");
            System.out.println("9 - Reiniciar jogo");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            option = scanner.nextInt();

            switch (option) {

                case 1:
                    board = new Board(args);
                    System.out.println("Novo jogo iniciado!");
                    board.display();
                    break;

                case 2:
                    System.out.print("Linha (0-8): ");
                    int previewRow = scanner.nextInt();

                    System.out.print("Coluna (0-8): ");
                    int previewColumn = scanner.nextInt();

                    board.previewPosition(previewRow, previewColumn);
                    break;

                case 3:
                    System.out.print("Linha (0-8): ");
                    int addRow = scanner.nextInt();

                    System.out.print("Coluna (0-8): ");
                    int addColumn = scanner.nextInt();

                    board.previewPosition(addRow, addColumn);

                    System.out.print("Valor (1-9): ");
                    int value = scanner.nextInt();

                    board.addNumber(addRow, addColumn, value);
                    break;

                case 4:
                    System.out.print("Linha (0-8): ");
                    int removeRow = scanner.nextInt();

                    System.out.print("Coluna (0-8): ");
                    int removeColumn = scanner.nextInt();

                    board.removeNumber(removeRow, removeColumn);
                    board.display();
                    break;

                case 5:
                    board.display();
                    break;

                case 6:
                    System.out.println("Status: " + board.getGameStatus());
                    break;

                case 7:
                    board.clear();
                    System.out.println("Jogo limpo (mantendo números fixos).");
                    board.display();
                    break;

                case 8:
                    if (!board.isComplete()) {
                        System.out.println("O jogo ainda não está completo.");
                    } else if (board.hasErrors()) {
                        System.out.println("O jogo está completo, mas contém erros.");
                    } else {
                        System.out.println("Parabéns! Sudoku completo e válido!");
                        option = 0;
                    }
                    break;

                case 9:
                    board.restart(args);
                    System.out.println("Jogo reiniciado!");
                    board.display();
                    break;

                case 0:
                    System.out.println("Encerrando jogo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (option != 0);

        scanner.close();
    }
}
