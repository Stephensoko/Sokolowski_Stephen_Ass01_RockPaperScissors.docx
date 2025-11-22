import java.util.Scanner;

public class Ass01_RockPaperScissors {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String playAgain;

        do {
            String playerA = "";
            String playerB = "";

            // --- Get move from Player A ---
            while (true) {
                System.out.print("Enter Player A move (R, P, S): ");
                playerA = in.nextLine().trim();
                if (playerA.equalsIgnoreCase("R") || playerA.equalsIgnoreCase("P") || playerA.equalsIgnoreCase("S")) {
                    break;
                }
                System.out.println("Invalid move! Please enter R, P, or S.");
            }

            // --- Get move from Player B ---
            while (true) {
                System.out.print("Enter Player B move (R, P, S): ");
                playerB = in.nextLine().trim();
                if (playerB.equalsIgnoreCase("R") || playerB.equalsIgnoreCase("P") || playerB.equalsIgnoreCase("S")) {
                    break;
                }
                System.out.println("Invalid move! Please enter R, P, or S.");
            }

            // --- Determine the winner ---
            if (playerA.equalsIgnoreCase(playerB)) {
                System.out.println(getMoveName(playerA) + " vs " + getMoveName(playerB) + " — It’s a Tie!");
            } else if (isAWinner(playerA, playerB)) {
                System.out.println(resultMessage(playerA, playerB) + " — Player A wins!");
            } else {
                System.out.println(resultMessage(playerB, playerA) + " — Player B wins!");
            }

            // --- Ask if user wants to play again ---
            System.out.print("Play again? [Y/N]: ");
            playAgain = in.nextLine().trim();

        } while (playAgain.equalsIgnoreCase("Y"));

        System.out.println("Thanks for playing!");
        in.close();
    }

    // Returns full move name
    public static String getMoveName(String move) {
        switch (move.toUpperCase()) {
            case "R": return "Rock";
            case "P": return "Paper";
            case "S": return "Scissors";
            default: return "";
        }
    }

    // Returns true if playerA beats playerB
    public static boolean isAWinner(String a, String b) {
        return (a.equalsIgnoreCase("R") && b.equalsIgnoreCase("S")) ||
                (a.equalsIgnoreCase("P") && b.equalsIgnoreCase("R")) ||
                (a.equalsIgnoreCase("S") && b.equalsIgnoreCase("P"));
    }

    // Returns result phrase
    public static String resultMessage(String winner, String loser) {
        if (winner.equalsIgnoreCase("R") && loser.equalsIgnoreCase("S"))
            return "Rock breaks Scissors";
        if (winner.equalsIgnoreCase("P") && loser.equalsIgnoreCase("R"))
            return "Paper covers Rock";
        if (winner.equalsIgnoreCase("S") && loser.equalsIgnoreCase("P"))
            return "Scissors cuts Paper";
        return "";
    }
}
