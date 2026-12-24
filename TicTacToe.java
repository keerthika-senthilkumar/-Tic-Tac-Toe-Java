
import java.util.Scanner;
import java.util.Random;

public class TicTacToe {

    static char[] board = {
        '1', '2', '3',
        '4', '5', '6',
        '7', '8', '9'
    };

    static Scanner sc = new Scanner(System.in);
    static Random random = new Random();

    static int playerScore = 0;
    static int computerScore = 0;

    public static void displayBoard() {

        System.out.println();
        System.out.println(" " + board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("---+---+---");
        System.out.println(" " + board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("---+---+---");
        System.out.println(" " + board[6] + " | " + board[7] + " | " + board[8]);
        System.out.println();

    }

    public static boolean checkWinner(char symbol) {

        int[][] win = {
            {0, 1, 2},
            {3, 4, 5},
            {6, 7, 8},
            {0, 3, 6},
            {1, 4, 7},
            {2, 5, 8},
            {0, 4, 8},
            {2, 4, 6}
        };

        for (int i = 0; i < win.length; i++) {

            if (board[win[i][0]] == symbol &&
                board[win[i][1]] == symbol &&
                board[win[i][2]] == symbol) {

                return true;
            }
        }

        return false;
    }

    public static boolean isDraw() {

        for (int i = 0; i < 9; i++) {

            if (board[i] != 'X' && board[i] != 'O') {
                return false;
            }
        }

        return true;
    }

    public static void resetBoard() {

        for (int i = 0; i < 9; i++) {
            board[i] = (char) ('1' + i);
        }
    }

    public static void main(String[] args) {

        int choice;

        System.out.println("===== TIC TAC TOE GAME =====");

        do {

            resetBoard();

            System.out.println("\nPlayer: X");
            System.out.println("Computer: O");

            while (true) {

                displayBoard();

                System.out.print("Enter your position (1-9): ");
                int position = sc.nextInt();

                if (position < 1 || position > 9) {
                    System.out.println("Invalid position! Try again.");
                    continue;
                }

                if (board[position - 1] == 'X' ||
                    board[position - 1] == 'O') {

                    System.out.println("Position already occupied! Try again.");
                    continue;
                }

                board[position - 1] = 'X';

                if (checkWinner('X')) {

                    displayBoard();
                    System.out.println("Congratulations! You won!");
                    playerScore++;
                    break;
                }

                if (isDraw()) {

                    displayBoard();
                    System.out.println("Game is a Draw!");
                    break;
                }

                int computerPosition;

                do {
                    computerPosition = random.nextInt(9);
                } while (board[computerPosition] == 'X' ||
                         board[computerPosition] == 'O');

                board[computerPosition] = 'O';

                System.out.println("Computer selected position: "
                                   + (computerPosition + 1));

                if (checkWinner('O')) {

                    displayBoard();
                    System.out.println("Computer won! Better luck next time.");
                    computerScore++;
                    break;
                }

                if (isDraw()) {

                    displayBoard();
                    System.out.println("Game is a Draw!");
                    break;
                }
            }

            System.out.println("\n===== SCORE BOARD =====");
            System.out.println("Player Score: " + playerScore);
            System.out.println("Computer Score: " + computerScore);

            System.out.println("\nDo you want to play again?");
            System.out.println("1. Yes");
            System.out.println("0. No");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

        } while (choice == 1);

        System.out.println("\nThank you for playing Tic Tac Toe!");

        sc.close();
    }
}
