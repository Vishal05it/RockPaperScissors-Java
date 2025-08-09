import java.util.*;
public class RockPaperScissors {
    static Scanner sc = new Scanner(System.in);
    //  MINI PROJECT - 3 :  **** ROCK PAPER SCISSORS GAME ****
    public static void rockPaperScissors() {
        char [] validMoves = {'r','s','p'};
        char[] moves = new char[2];
        System.out.println("***** RULES *****");
        System.out.println("Valid inputs are : ");
        System.out.println("R or r for Rock, S or s for Scissors and P or p for Paper.");
        System.out.println("1 -> Enter only valid moves.");
        System.out.println();
        System.out.println("*** Good luck, the game has started ***");
        System.out.println();
        System.out.println("Player 1's turn ");
        System.out.println("Player 1 enter your move :  ");
        moves[0] = sc.next().charAt(0);
        System.out.println();
        moves[1] = validMoves[(int) (Math.random() * 3)];
        if (moves[0] == 'r' || moves[0] == 'R' || moves[0] == 'p' || moves[0] == 'P' || moves[0] == 's' || moves[0] == 'S') {
            // WINNING CONDITIONS //
            // 1. Rock vs Scissors
            if ((moves[0] == 'r' || moves[0] == 'R') && moves[1] == 's') {
                System.out.println("** CONGRATS **");
                System.out.println("Player 1 wins because of entering " + moves[0]+".");
            } else if ((moves[0] == 's' || moves[0] == 'S') && moves[1] == 'r') {
                System.out.println("** CONGRATS **");
                System.out.println("Player 2 wins because of entering " + moves[1]+".");
            }
            // 2. Scissors vs Paper
            else if ((moves[0] == 's' || moves[0] == 'S') && moves[1] == 'p') {
                System.out.println("** CONGRATS **");
                System.out.println("Player 1 wins because of entering " + moves[0]+".");
            } else if ((moves[0] == 'p' || moves[0] == 'P') && moves[1] == 's') {
                System.out.println("** CONGRATS **");
                System.out.println("Player 2 wins because of entering " + moves[1]+".");
            }
            // 3. Paper vs Rock
            else if ((moves[0] == 'r' || moves[0] == 'R') && moves[1] == 'p') {
                System.out.println("** CONGRATS **");
                System.out.println("Player 2 wins because of entering " + moves[1]+".");
                return;
            } else if ((moves[0] == 'p' || moves[0] == 'P') && moves[1] == 'r') {
                System.out.println("** CONGRATS **");
                System.out.println("Player 1 wins because of entering " + moves[0] +".");
            } else {
                System.out.println("Round Draw, because Player 1 entered " + moves[0] + " Player 2 entered " + moves[1]+".");
            }
        }
        // INVALID INPUT HANDLING
        else System.out.println("Please enter a valid move( See Rule 1).");
    }
    public static void restartRockPaperScissors() {
        int start;
        int restart;
        int total_rounds =0;
        System.out.println("Do you want to start the game ?");
        System.out.println("Enter 1, if yes otherwise enter any other digit : ");
        start = sc.nextInt();
        if (start != 1) {
            System.out.println("**** GAME OVER ****");
            System.out.println("Number of rounds played : " + total_rounds);
            return;
        }
        else {
            rockPaperScissors();
            System.out.println("**** GAME OVER ****");
            total_rounds++;
            System.out.println("Number of rounds played : " + total_rounds);
        }
        while (true) {
            System.out.println("Do you want to restart the game ?");
            System.out.println("Enter 1, if yes otherwise enter any other digit : ");
            restart = sc.nextInt();
            if (restart != 1) {
                System.out.println("**** GAME OVER ****");
                System.out.println("Number of rounds played : " + total_rounds);
                return;
            }
            else {
                rockPaperScissors();
                System.out.println("**** GAME OVER ****");
                total_rounds++;
                System.out.println("Number of rounds played : " + total_rounds);
            }
        }
    }
    public static void main(String[] args) {
        restartRockPaperScissors();
    }
}


