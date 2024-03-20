package Main;

public class Board {
    
    private Piece[][] board;

    public Board() {
        board = new Piece[5][5];
    }
    
    public Piece getPiece(int x, int y) {
        return board[y][x];
    }
    
    public void placePiece(Piece piece, int x, int y) {
        board[y][x] = piece;
    }
}
