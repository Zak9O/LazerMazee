package Main;

public class Board {
    
    private Piece[][] board;
    private Boolean[][] fixed;
    private Boolean[][] rotateable;

    public Board() {
        board = new Piece[5][5];
        fixed = new Boolean[5][5];
        rotateable = new Boolean[5][5];
    }
    
    public void placePiece(Piece piece, int x, int y) {
        board[y][x] = piece;
    }
    
    public void placeFixedPiece(Piece piece, int x, int y) {
        fixed[y][x] = true;
        placePiece(piece, x, y);
    }
    
    public void placeFixedAndNonRotatablePiece(Piece piece, int x, int y) {
        fixed[y][x] = true;
        rotateable[y][x] = false;
        placePiece(piece, x, y);
    }
}
