import java.util.*;

public class TicTacToeGame {
    static char board[][] = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '},
    };

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("welcome to TIC-TAC-TOE game!!!....");
        char player = 'X';
        boolean run = false;
        while (!run) {
            printboard();
            System.out.println("player : "+player);
            System.out.println("enter the row and columns 0,1 or 2");
            int r = s.nextInt();
            int c = s.nextInt();
            if (r < 0 || r > 2 || c < 0 || c > 2 || board[r][c] != ' ') {
                System.out.println("Enter Invalid Move!!.....");
                continue;
            }
            board[r][c] = player;
            if (win(player)) {
                printboard();
                System.out.println("player " + player + " is Win!!!");
                run = true;
            } else if (full()) {
                printboard();
                System.out.println("Match is draw!!");
                run = true;

            } else {
                player = (player == 'X') ? 'O' : 'X';
            }

        }

    }

    public static boolean full() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == ' ')
                    return false;
        return true;
    }

    public static boolean win(char player) {
        // Rows
        for (int i = 0; i < 3; i++)
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player)
                return true;

        // Columns
        for (int i = 0; i < 3; i++)
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player)
                return true;

        // Diagonals
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player)
            return true;

        if (board[0][2] == player && board[1][1] == player && board[2][0] == player)
            return true;

        return false;
    }

    public static void printboard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }
}


