import java.util.Scanner;

public class Jokenpo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int N;
        int pMove = 0;
        int mMove;
        int userWins = 0;
        int machWins = 0;

        System.out.println("How many rounds?");
        N = scan.nextInt();

        while(N % 2 != 1){
            System.out.println("'N' must be a odd number!!!Enter again");
            N = scan.nextInt();
        }

        System.out.println("(1) - Rock");
        System.out.println("(2) - Scissor");
        System.out.println("(3) - Paper");

        int[] userMoves = new int[3];
        int[] machMoves = new int[3];

        for (int round = 1; round <= N; round++) {
            System.out.println("Round " + round);
            System.out.println("What is your move?");

            pMove = scan.nextInt();

            if (pMove == 1) userMoves[0]++;
            else if (pMove == 2) userMoves[1]++;
            else if (pMove == 3) userMoves[2]++;

            mMove = randomMove();

            if (mMove == 1) machMoves[0]++;
            else if (mMove == 2) machMoves[1]++;
            else if (mMove == 3) machMoves[2]++;

            System.out.println(mMove);
            String result = whoWinAndWhy(pMove, mMove);
            System.out.println(result);

            if (result.contains("You win")) {
                userWins++;
            } else if (result.contains("Machine wins")) {
                machWins++;
            }

            System.out.println("Score: You " + userWins + " - Machine " + machWins);
            System.out.println();
        }

        if (userWins > machWins) {
            System.out.println("You win the game!");
        } else if (machWins > userWins) {
            System.out.println("Machine wins the game!");
        } else {
            System.out.println("It's a draw!");
        }

        System.out.println();

        System.out.println("User's moves");
        System.out.println("Rock: " + userMoves[0]);
        System.out.println("Scissor: " + userMoves[1]);
        System.out.println("Paper: " + userMoves[2]);
        
        System.out.println();

        System.out.println("Machine's moves");
        System.out.println("Rock: " + machMoves[0]);
        System.out.println("Scissor: " + machMoves[1]);
        System.out.println("Paper: " + machMoves[2]);

        scan.close();
    }

    public static int randomMove() {
        return (int) (Math.random() * 3) + 1;  
    }

    public static String whoWinAndWhy(int pMove, int mMove) {
        if (pMove == mMove) {
            return "It's a draw! Both chose the same.";
        } else if ((pMove == 1 && mMove == 2) || (pMove == 2 && mMove == 3) || (pMove == 3 && mMove == 1)) {
            String reason = getReason(pMove, mMove);
            return "You win! " + reason;
        } else {
            String reason = getReason(mMove, pMove);
            return "Machine wins! " + reason;
        }
    }

    public static String getReason(int winnerMove, int loserMove) {
        if (winnerMove == 1 && loserMove == 2) {
            return "Rock crushes Scissors.";
        } else if (winnerMove == 2 && loserMove == 3) {
            return "Scissors cuts Paper.";
        } else if (winnerMove == 3 && loserMove == 1) {
            return "Paper covers Rock.";
        } else if (loserMove == 1 && winnerMove == 2) {
            return "Rock is crushed by Scissors.";
        } else if (loserMove == 2 && winnerMove == 3) {
            return "Scissors are cut by Paper.";
        } else if (loserMove == 3 && winnerMove == 1) {
            return "Paper is covered by Rock.";
        }
        return "";
    }
}
