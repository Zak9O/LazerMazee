package Main.Boards;


import Main.MoveStatusCode;
import Main.Orientations.Orientation;
import Main.Orientations.OrientationENUM;
import Main.Pieces.LaserPiece;
import Main.Orientations.Orientation;
import Main.Pieces.Piece;
import Main.Point;
import Main.Verifier.LaserShot;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import Main.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static Main.Orientations.OrientationENUM.DOWN;
import static Main.Settings.getSettings;


import static Main.GameMode.StandardMode;
import static Main.Settings.getSettings;

public class StandardBoard extends Board {

    private List<PieceOnBoard> board = new ArrayList<>();
    private final int size = 5;
    public final static Orientation DEFAULT_ORIENTATION = new Orientation(DOWN.degrees);

    public Board() {
    }

    public boolean isOutOfBounds(double x, double y) {

        boolean isOutOfBound = x < 0 || x >= size || y < 0 || y >= size;
        return isOutOfBound;
    }

    public boolean isOutOfBounds(Point point) {
        return isOutOfBounds(point.x, point.y);
    }

    public boolean isOccupied(double x, double y) {
        return getPieceOnBoard(x, y) != null;
    }

    public boolean isOccupied(Point point) {
        return isOccupied(point.x, point.y);
    }

    public List<Piece> getPiecesOnBoard() {

        return board.stream().map(pieceOnBoard -> pieceOnBoard.piece).collect(Collectors.toList());
    }

    public MoveStatusCode placePiece(Piece piece, Orientation orientation, double x, double y) {
        boolean isOutOfBounds = isOutOfBounds(x, y);
        if (isOutOfBounds) return MoveStatusCode.OutOfBounds;

        boolean isPositionOccupied = getPieceOnBoard(x, y) != null;
        if (isPositionOccupied) return MoveStatusCode.OccupiedPosition;

        Point point = getPositionOfPiece(piece);
        boolean isPieceOnBoard = (point != null);

        if (isPieceOnBoard) {
            if (!piece.getIsMovable()) return MoveStatusCode.TriedToMoveFixedPiece;
            removePieceAt(point);
        }

        PieceOnBoard pieceOnBoard = new PieceOnBoard(x, y, piece, orientation);
        board.add(pieceOnBoard);
        return MoveStatusCode.OK;
    }

    public MoveStatusCode rotatePiece(Piece piece, Orientation orientation) {
        if (!piece.getIsRotatable()) return MoveStatusCode.NonRotatablePiece;

        Point point = getPositionOfPiece(piece);
        if (point == null) return MoveStatusCode.PieceNotOnBoard;

        PieceOnBoard pieceOnBoard = getPieceOnBoard(point);
        pieceOnBoard.orientation = orientation;

        return MoveStatusCode.OK;
    }

    public MoveStatusCode placePiece(Piece piece, double x, double y) {
        return placePiece(piece, DEFAULT_ORIENTATION, x, y);
    }


    public Point getPositionOfPiece(Piece piece) {
        for (PieceOnBoard pieceOnBoard : board) {
            if (pieceOnBoard.piece == piece) return pieceOnBoard.getPosition();
        }
        return null;
    }

    public Piece findFirstPiece(Class<? extends Piece> pieceType) {
        for (PieceOnBoard pieceOnBoard : board) {
            if (pieceOnBoard.piece.getClass() == pieceType) return pieceOnBoard.piece;
        }
        return null;
    }

    public void removePieceAt(Point point) {

        board.removeIf(pieceOnBoard -> pieceOnBoard.getPosition().equals(point));
    }

    public void removePieceAt(double x, double y) {
        removePieceAt(new Point(x, y));
    }

    public Piece getPiece(double x, double y) {
        PieceOnBoard pieceOnBoard = getPieceOnBoard(x, y);
        if (pieceOnBoard == null) return null;
        return pieceOnBoard.piece;
    }

    public Piece getPiece(Point point) {
        return getPiece(point.x, point.y);
    }

    private PieceOnBoard getPieceOnBoard(double x, double y) {
        for (PieceOnBoard pieceOnBoard : board) {
            if ((Math.abs(pieceOnBoard.x - x)) < getSettings().TOLERENCE && (Math.abs(pieceOnBoard.y-y)) < getSettings().TOLERENCE) {
                return pieceOnBoard;
            }

        }
        return null;
    }

    public List<PieceOnBoard> getBoard() {
        return board;
    }
    private PieceOnBoard getPieceOnBoard(Point point) {
        return getPieceOnBoard(point.x, point.y);
    }

    public Orientation getOrientationOf(Piece piece) {
        Point point = getPositionOfPiece(piece);
        return getPieceOnBoard(point).orientation;
    }


    @Override
    public Point getLasersFirstPosition(LaserPiece laserPiece) {
        return getPositionOfPiece(laserPiece);
    }

    @Override
    public boolean isPieceHit(LaserShot laserShot) {
        Piece piece = getPiece(laserShot.getCoordinates());
        return piece != null;
    }

    @Override
    public Orientation[] getResultOfHit(Piece piece, LaserShot laserShot) {
        return piece.hitByLaser(StandardMode, laserShot.getOrientation(), getOrientationOf(piece));


    }


    @Override
    public String toString() {
        PieceOnBoard[][] boardArray = new PieceOnBoard[size][size];
        for (PieceOnBoard pieceOnBoard : board) {
            boardArray[(int) (4 - pieceOnBoard.y)][(int) pieceOnBoard.x] = pieceOnBoard;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Board:\n");
        for (int y = 0; y < size; y++) {
            sb.append(4 - y).append(" ");
            for (int x = 0; x < size; x++) {
                PieceOnBoard pieceOnBoard = boardArray[y][x];
                sb.append(pieceOnBoard == null ? " " : pieceOnBoard.piece.getClass().getSimpleName().charAt(0));
                sb.append(" ");
            }
            sb.append("\n");
        }
        sb.append("  0 1 2 3 4\n");
        return sb.toString();
    }

    @Override
    public int hashCode() {
        int result = 7;
        int c1;
        c1 = this.getBoard().hashCode();
        result = 37*result*c1;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        StandardBoard other = (StandardBoard) obj;
        return (board.equals(other.board));
    }

    private static class PieceOnBoard {
        @JsonProperty("piece")
        private Piece piece;
        @JsonProperty("orientation")
        private Orientation orientation;
        @JsonProperty("x")
        private double x;
        @JsonProperty("y")
        private double y;

        @JsonIgnore
        public Point getPosition() {
            return new Point(x, y);
        }

        public Orientation getOrientation() {
            return this.orientation;
        }

        public Piece getPiece() {
            return this.piece;
        }

        @Override
        public String toString() {
            return "PieceOnBoard: " + piece.getClass();
        }

        @JsonCreator
        public PieceOnBoard(@JsonProperty("x") double x, @JsonProperty("y") double y, @JsonProperty("piece") Piece piece, @JsonProperty("orientation") Orientation orientation) {
            this.x = x;
            this.y = y;
            this.piece = piece;
            this.orientation = orientation;
        }

        @Override
        public int hashCode() {
            int result = 7;
            int c1,c2,c3;
            c1 = this.getPosition().hashCode();
            c2 = this.getOrientation().hashCode();
            c3 = this.getPiece().hashCode();
            result = 37*result* (c1+c2+c3);
            return result;
        }


        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            PieceOnBoard other = (PieceOnBoard) obj;
            return (this.getPosition().equals(other.getPosition()) && (this.orientation.equals(other.getOrientation()) && (this.piece.equals(other.getPiece()))));
            return (this.getPosition().equals(other.getPosition()) && (this.orientation.equals(other.getOrientation())) && (this.piece.equals(other.getPiece())));
        }

        }


    }

