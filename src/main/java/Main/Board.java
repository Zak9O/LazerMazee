package Main;

import java.util.ArrayList;

public class Board {
    
    private Piece[][] board;

    public Board() {
        board = new Piece[5][5];
    }
    
    public Board(ArrayList<PieceWithCoordinates> pieces) {
        this();
        for (PieceWithCoordinates piece : pieces) {
            placePiece(piece.getPiece(), piece.getX(), piece.getY());
        }
    }
    
    public Piece getPiece(int x, int y) {
        return board[y][x];
    }
    
    public void placePiece(Piece piece, int x, int y) {
        board[y][x] = piece;
    }
}
