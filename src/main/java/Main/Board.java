package Main;

import Exceptions.PieceIsFixedException;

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
        Boolean isFixed = fixed[y][x];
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

    public Piece getPiece(int x, int y) {
        return board[y][x];
    }

    public void movePiece(int fromX, int fromY, int toX, int toY) throws PieceIsFixedException {
        Boolean isFixed = fixed[fromY][fromX];
        if (isFixed) throw new PieceIsFixedException();
        board[toY][toX] = board[fromY][fromX];
        board[fromY][fromX] = null;
    }
}
