package Main;

import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;

import java.awt.*;

public class Board {

    private final PieceOnBoard[][] board;
    public final static Orientation DEFAULT_ORIENTATION = Orientation.DOWN;

    public Board() {
        int size = 5;
        board = new PieceOnBoard[size][size];
    }

    public MoveStatusCode placePiece(Piece piece, int x, int y) {
        boolean isOutOfBounds = x < 0 || x >= board[0].length || y < 0 || y >= board.length;
        if (isOutOfBounds) return MoveStatusCode.OutOfBounds;

        boolean isPositionOccupied = getPieceOnBoard(x, y) != null;
        if (isPositionOccupied) return MoveStatusCode.OccupiedPosition;

        Point point = positionOfPiece(piece);
        boolean isPieceOnBoard = (point != null);

        if (isPieceOnBoard) {
            if (!piece.isMovable()) return MoveStatusCode.TriedToMoveFixedPiece;
            removePieceAt(point);
        }

        board[y][x] = new PieceOnBoard(piece, DEFAULT_ORIENTATION);
        return MoveStatusCode.OK;
    }

    public MoveStatusCode rotatePiece(Piece piece, Orientation orientation) {
        if (!piece.isRotatable()) return MoveStatusCode.NonRotatablePiece;

        Point point = positionOfPiece(piece);
        if (point == null) return MoveStatusCode.PieceNotOnBoard;

        PieceOnBoard pieceOnBoard = getPieceOnBoard(point);
        pieceOnBoard.orientation=orientation;

        return MoveStatusCode.OK;
    }
    
    public MoveStatusCode placePiece(Piece piece, Orientation orientation, int x, int y) {
        MoveStatusCode response = placePiece(piece, x, y);
        if (response != MoveStatusCode.OK)
            return response;

        return rotatePiece(piece, orientation);
    }

    public Point positionOfPiece(Piece piece) {
        for (int y = 0; y < board.length; y++) {
            for (int x = 0; x < board[y].length; x++) {
                PieceOnBoard pieceOnBoard = board[y][x];
                if (pieceOnBoard == null) continue;
                if (pieceOnBoard.piece == piece) {
                    return new Point(x, y);
                }
            }
        }
        return null;
    }

    public LaserPiece tryFindLaserPiece() {
        for (int y = 0; y < board.length; y++) {
            for (int x = 0; x < board[y].length; x++) {
                PieceOnBoard pieceOnBoard = board[y][x];
                if (pieceOnBoard == null) continue;
                if (pieceOnBoard.piece instanceof LaserPiece) {
                    return (LaserPiece) pieceOnBoard.piece;
                }
            }
        }
        return null;
    }

    private void removePieceAt(Point point) {
        board[point.y][point.x] = null;
    }

    public Piece getPiece(Point coordinates) {
        PieceOnBoard pieceOnBoard = getPieceOnBoard(coordinates.x, coordinates.y);
        if (pieceOnBoard == null) return null;
        return pieceOnBoard.piece;
    }

    public Piece getPiece(int x, int y) {
        PieceOnBoard pieceOnBoard = getPieceOnBoard(x, y);
        if (pieceOnBoard == null) return null;
        return pieceOnBoard.piece;
    }

    public Piece getPiece(Point point) {
        return getPiece(point.x, point.y);
    }




    private PieceOnBoard getPieceOnBoard(int x, int y) {
        return board[y][x];
    }

    private PieceOnBoard getPieceOnBoard(Point point) {
        return getPieceOnBoard(point.x, point.y);
    }
    
    public Orientation getOrientationOf(Piece piece) {
        Point point = positionOfPiece(piece);
        return getPieceOnBoard(point).orientation;
    }

    private static class PieceOnBoard {

        private Piece piece;
        private Orientation orientation;

        public PieceOnBoard(Piece piece, Orientation orientation) {
            this.piece = piece;
            this.orientation = orientation;
        }

        public Orientation getOrientation() {
            return orientation;
        }

        public void setOrientation(Orientation orientation) {
            this.orientation = orientation;
        }
    }


    public int getLengthOfBoard(){
        return board.length;
    }
}

