import java.util.Scanner;

public class TicTacToe {

    static char[][] board = {
            {'1','2','3'},
            {'4','5','6'},
            {'7','8','9'}
    };

    static char currentPlayer = 'X';

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true) {

            printBoard();

            System.out.print(
                    "Player "
                            + currentPlayer
                            + " Enter Position: ");

            int pos = sc.nextInt();

            placeMark(pos);

            if(checkWinner()) {

                printBoard();

                System.out.println(
                        "Player "
                                + currentPlayer
                                + " Wins!");

                break;
            }

            switchPlayer();
        }
    }

    static void printBoard() {

        System.out.println();

        for(int i=0;i<3;i++) {

            for(int j=0;j<3;j++) {

                System.out.print(
                        board[i][j] + " ");

            }

            System.out.println();
        }
    }

    static void placeMark(int pos) {

        for(int i=0;i<3;i++) {

            for(int j=0;j<3;j++) {

                if(board[i][j]
                        == Character.forDigit(pos,10)) {

                    board[i][j]
                            = currentPlayer;
                }
            }
        }
    }

    static void switchPlayer() {

        currentPlayer =
                (currentPlayer == 'X')
                        ? 'O'
                        : 'X';
    }

    static boolean checkWinner() {

        for(int i=0;i<3;i++) {

            if(board[i][0]
                    == board[i][1]
                    && board[i][1]
                    == board[i][2])

                return true;

            if(board[0][i]
                    == board[1][i]
                    && board[1][i]
                    == board[2][i])

                return true;
        }

        if(board[0][0]
                == board[1][1]
                && board[1][1]
                == board[2][2])

            return true;

        if(board[0][2]
                == board[1][1]
                && board[1][1]
                == board[2][0])

            return true;

        return false;
    }
}