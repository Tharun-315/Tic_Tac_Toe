import java.util.Random;

public class  TicTacToe_uc2{

    public static void main(String[] args) {
        String player1 = "Player 1";
        String player2 = "Player 2";
        char symbol1, symbol2;
        Random rand = new Random();
        int toss = rand.nextInt(2);

        String currentPlayer;

        if (toss == 0) {
            currentPlayer = player1;
            symbol1 = 'X';
            symbol2 = 'O';
        } else {
            currentPlayer = player2;
            symbol1 = 'X';
            symbol2 = 'O';
        }
        System.out.println("=== Toss Result ===");
        System.out.println("Toss Value: " + toss);

        System.out.println(player1 + " Symbol: " + symbol1);
        System.out.println(player2 + " Symbol: " + symbol2);

        System.out.println("First Turn: " + currentPlayer);
    }
}