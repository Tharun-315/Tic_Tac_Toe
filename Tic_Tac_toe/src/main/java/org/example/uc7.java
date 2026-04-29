import java.util.Random;
public class TicTacToe {
    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };
    public static boolean isValidMove(int row, int col) {
        return board[row][col] == ' ';
    }
    public static void computerMove() {
        Random rand = new Random();
        int slot;
        int row, col;
        while (true) {
            slot = rand.nextInt(9) + 1;
            row = (slot - 1) / 3;
            col = (slot - 1) % 3;
            if (isValidMove(row, col)) {
                board[row][col] = 'O'; // Computer symbol
                System.out.println("Computer chose slot: " + slot);
                break;
            }
        }
    }
    public static void printBoard() {
        for (int i = 0; i < 3; i++) {
            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
        }
    }
    public static void main(String[] args) {
        computerMove();
        printBoard();
    }
}