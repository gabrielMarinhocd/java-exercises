package gabrielmsantos.com.br.sudoku;

public class Board {

    private int[][] board = new int[9][9];
    private boolean[][] fixedCells = new boolean[9][9];

    public Board(String[] args) {
        initialize(args);
    }

    // ==============================
    // INITIALIZATION
    // ==============================

    private void initialize(String[] args) {

        for (String arg : args) {

            String[] parts = arg.split(",");

            if (parts.length == 3) {

                int row = Integer.parseInt(parts[0]);
                int col = Integer.parseInt(parts[1]);
                int value = Integer.parseInt(parts[2]);

                if (isPositionValid(row, col) && value >= 1 && value <= 9) {
                    board[row][col] = value;
                    fixedCells[row][col] = true;
                }
            }
        }
    }

    public void restart(String[] args) {
        board = new int[9][9];
        fixedCells = new boolean[9][9];
        initialize(args);
    }

    // ==============================
    // DISPLAY
    // ==============================

    public void display() {

        System.out.println("\n=== TABULEIRO SUDOKU ===");

        for (int i = 0; i < 9; i++) {

            if (i % 3 == 0) {
                System.out.println("-------------------------");
            }

            for (int j = 0; j < 9; j++) {

                if (j % 3 == 0) System.out.print("| ");

                if (board[i][j] == 0) {
                    System.out.print(". ");
                } else {
                    System.out.print(board[i][j] + " ");
                }
            }
            System.out.println("|");
        }

        System.out.println("-------------------------");
    }

    // ==============================
    // PREVIEW
    // ==============================

    public void previewPosition(int row, int col) {

        if (!isPositionValid(row, col)) {
            System.out.println("Posição inválida.");
            return;
        }

        System.out.println("\n=== PREVIEW DA POSIÇÃO [" + row + "," + col + "] ===");

        if (fixedCells[row][col]) {
            System.out.println("Esta é uma célula fixa. Não pode ser modificada.");
        }

        if (board[row][col] != 0) {
            System.out.println("Valor atual: " + board[row][col]);
        }

        showBlock(row, col);
        showAvailableNumbers(row, col);
    }

    private void showBlock(int row, int col) {

        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;

        System.out.println("\nBloco 3x3:");

        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {

                if (i == row && j == col) {
                    System.out.print("[" + (board[i][j] == 0 ? "." : board[i][j]) + "] ");
                } else {
                    System.out.print(" " + (board[i][j] == 0 ? "." : board[i][j]) + "  ");
                }
            }
            System.out.println();
        }
    }

    private void showAvailableNumbers(int row, int col) {

        if (board[row][col] != 0) {
            System.out.println("\nSem números disponíveis (já preenchido).");
            return;
        }

        System.out.print("\nNúmeros disponíveis: ");

        boolean found = false;

        for (int num = 1; num <= 9; num++) {

            if (!existsInRow(row, col, num) &&
                    !existsInColumn(row, col, num) &&
                    !existsInBlock(row, col, num)) {

                System.out.print(num + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.print("Nenhum (conflito detectado)");
        }

        System.out.println();
    }

    // ==============================
    // GAME ACTIONS
    // ==============================

    public void addNumber(int row, int col, int value) {

        if (!isPositionValid(row, col)) {
            System.out.println("Posição inválida.");
            return;
        }

        if (value < 1 || value > 9) {
            System.out.println("O valor deve estar entre 1 e 9.");
            return;
        }

        if (fixedCells[row][col]) {
            System.out.println("Não é possível modificar uma célula fixa.");
            return;
        }

        if (board[row][col] != 0) {
            System.out.println("Célula já preenchida.");
            return;
        }

        if (!isMoveValid(row, col, value)) {
            System.out.println("Movimento inválido.");
            return;
        }

        board[row][col] = value;
        System.out.println("Número adicionado com sucesso.");
    }

    public void removeNumber(int row, int col) {

        if (!isPositionValid(row, col)) {
            System.out.println("Posição inválida.");
            return;
        }

        if (fixedCells[row][col]) {
            System.out.println("Não é possível remover uma célula fixa.");
            return;
        }

        board[row][col] = 0;
        System.out.println("Número removido.");
    }

    public void clear() {

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                if (!fixedCells[i][j]) {
                    board[i][j] = 0;
                }
            }
        }
    }

    // ==============================
    // GAME STATUS
    // ==============================

    public boolean isComplete() {

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                if (board[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean hasErrors() {

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {

                int value = board[row][col];

                if (value != 0) {

                    board[row][col] = 0;

                    if (!isMoveValid(row, col, value)) {
                        board[row][col] = value;
                        return true;
                    }

                    board[row][col] = value;
                }
            }
        }

        return false;
    }

    public String getGameStatus() {

        boolean empty = true;

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                if (board[i][j] != 0) {
                    empty = false;
                }
            }
        }

        if (empty) return "Não iniciado (sem erros)";

        if (isComplete()) {
            return hasErrors() ? "Completo com erros" : "Completo sem erros";
        }

        return hasErrors() ? "Incompleto com erros" : "Incompleto sem erros";
    }

    // ==============================
    // VALIDATIONS
    // ==============================

    private boolean isMoveValid(int row, int col, int value) {

        if (!isPositionValid(row, col)) return false;

        if (existsInRow(row, col, value)) return false;
        if (existsInColumn(row, col, value)) return false;
        if (existsInBlock(row, col, value)) return false;

        return true;
    }

    private boolean isPositionValid(int row, int col) {
        return row >= 0 && row < 9 &&
                col >= 0 && col < 9;
    }

    private boolean existsInRow(int row, int currentCol, int value) {

        for (int j = 0; j < 9; j++) {
            if (j != currentCol && board[row][j] == value) {
                return true;
            }
        }
        return false;
    }

    private boolean existsInColumn(int currentRow, int col, int value) {

        for (int i = 0; i < 9; i++) {
            if (i != currentRow && board[i][col] == value) {
                return true;
            }
        }
        return false;
    }

    private boolean existsInBlock(int row, int col, int value) {

        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;

        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {

                if ((i != row || j != col) &&
                        board[i][j] == value) {
                    return true;
                }
            }
        }
        return false;
    }
}
