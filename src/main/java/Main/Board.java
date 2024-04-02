package Main;

import Main.Pieces.Piece;

import java.awt.*;

public class Board {

    private Piece[][] board;

    public Board() {
        board = new Piece[5][5];
    }

    public MoveStatusCode placePiece(Piece piece, int x, int y) {
        boolean isOutOfBounds = x < 0 || x >= board[0].length || y < 0 || y >= board.length;
        if (isOutOfBounds) return MoveStatusCode.OutOfBounds;
        
        boolean isPositionOccupied = getPiece(x, y) != null;
        if (isPositionOccupied) return MoveStatusCode.OccupiedPosition;

        Point point = positionOfPiece(piece);
        boolean isPieceOnBoard = point != null;

        if (isPieceOnBoard) {
            if (!piece.isMovable()) return MoveStatusCode.TriedToMoveFixedPiece;
            removePieceAt(point);
        }

        board[y][x] = piece;
        return MoveStatusCode.OK;
    }

    private Point positionOfPiece(Piece piece) {
        for (int y = 0; y < board.length; y++) {
            for (int x = 0; x < board[y].length; x++) {
                if (board[y][x] == piece) {
                    return new Point(x, y);
                }
            }
        }
        return null;
    }

    private void removePieceAt(Point point) {
        board[point.y][point.x] = null;
    }

    public Piece getPiece(int x, int y) {
        return board[y][x];
    }

    public Orientation rotatePiece(Piece piece, Orientation orientation) {
        return orientation; // CHANGE ME PLEASE!
    }
}
