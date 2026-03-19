public class n-queens {
    public static void nqueens(char board[][],int row){
        if(row==borad.length){
            printboard(board);
            return;

        }
        for(int j=0;j<board.length;j++){
            board[row][j]='q';
            nqueens(board,row+1);
            board[row][j]='.';

        }
    }
    public static void print(char board[][]){
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board.length;j++){
                System.out.print(board[i][j]+"");

            }
        }
        System.out.println();

    }
    public static void main(String args[]){
        char chessboard[][]=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='.';

            }
        }
        nqueens(board,0);
    }
}
