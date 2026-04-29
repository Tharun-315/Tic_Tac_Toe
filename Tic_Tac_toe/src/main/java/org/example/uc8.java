import java.util.Random;
import java.util.Scanner;
public class TicTacToe {
    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };
    static Scanner sc = new Scanner(System.in);
    public static void printBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
        }
        System.out.println();
    }
    public static boolean isValidMove(int row, int col) {
        return board[row][col] == ' ';
    }
    public static void playerMove() {
        int slot, row, col;
        while (true) {
            System.out.print("Enter slot (1-9): ");
            slot = sc.nextInt();

            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

            if (slot >= 1 && slot <= 9 && isValidMove(row, col)) {
                board[row][col] = 'X';
                break;
            } else {
                System.out.println("Invalid move! Try again.");
            }
        }
    }

    public static void computerMove() {
        Random rand = new Random();
        int slot, row, col;

        while (true) {
            slot = rand.nextInt(9) + 1;
            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

            if (isValidMove(row, col)) {
                board[row][col] = 'O';
                System.out.println("Computer chose: " + slot);
                break;
            }
        }
    }

    public static boolean checkWin(char s) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == s && board[i][1] == s && board[i][2] == s) return true;
            if (board[0][i] == s && board[1][i] == s && board[2][i] == s) return true;
        }
        if (board[0][0] == s && board[1][1] == s && board[2][2] == s) return true;
        if (board[0][2] == s && board[1][1] == s && board[2][0] == s) return true;

        return false;
    }

    public static boolean isDraw() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ')
                    return false;
        return true;
    }

    public static void gameLoop() {
        boolean gameOver = false;
        boolean playerTurn = true;

        while (!gameOver) {

            printBoard();

            if (playerTurn) {
                playerMove();

                if (checkWin('X')) {
                    printBoard();
                    System.out.println("🎉 Player wins!");
                    gameOver = true;
                }

            } else {
                computerMove();

                if (checkWin('O')) {
                    printBoard();
                    System.out.println("💻 Computer wins!");
                    gameOver = true;
                }
            }

            if (!gameOver && isDraw()) {
                printBoard();
                System.out.println("🤝 It's a Draw!");
                gameOver = true;
            }

            playerTurn = !playerTurn;
        }
    }
    public static void main(String[] args) {
        gameLoop();
    }
}