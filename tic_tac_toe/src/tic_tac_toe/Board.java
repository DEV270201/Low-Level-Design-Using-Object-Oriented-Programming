package tic_tac_toe;

// this class will be responsible for managing board related operations

public class Board {
    public int size;
    public PlayingPiece[][] board;

    Board(int size){
        this.size = size;
        board = new PlayingPiece[size][size];
    }

    public boolean isFull(){
        //iterate over the board to check if there is an empty space or not
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(board[i][j] == null)
                    return false;
            }
        }

        return true;
    }

    public boolean makeMove(int row, int column, PlayingPiece piece){
        if(row >= size || row < 0 || column >= size || column < 0)
            return false;

        if(board[row][column] != null)
            return false;

        board[row][column] = piece;
        return true;
    }

    public boolean checkWinner(PlayingPiece piece, int r, int c){
        //check if the player is a winner or not
        boolean row = true;
        boolean column = true;
        boolean diagonal = true;
        boolean anti_diagonal = true;

        //check for row
        for(int i=0;i<size;i++){
            if(board[r][i] == null || board[r][i] != piece){
                row = false;
                break;
            }
        }

        //check for column
        for(int i=0;i<size;i++){
            if(board[i][c] == null || board[i][c] != piece){
                column = false;
                break;
            }
        }

        //check for diagonal
        for(int i=0;i<size;i++){
            if(board[i][i] == null || board[i][i] != piece){
                diagonal = false;
                break;
            }
        }

        //check for anti diagonal
        for(int i=0;i<size;i++){
            if(board[size-1-i][size-1-i] == null || board[size-1-i][size-1-i] != piece){
                anti_diagonal = false;
                break;
            }
        }

        return row || column || diagonal || anti_diagonal;
    }
}
