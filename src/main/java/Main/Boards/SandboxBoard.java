package Main.Boards;


import Main.MoveStatusCode;
import Main.Orientations.Orientation;
import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;
import Main.Pieces.Types.Area;
import Main.Point;
import Main.Shapes.*;
import Main.Verifier.LaserShot;


import java.util.ArrayList;
import java.util.List;

import static Main.GameMode.SandboxMode;
import static Main.GameMode.StandardMode;
import static Main.Settings.*;
import static Main.Shapes.ShapeType.CIRCLE;

public class SandboxBoard extends Board {

    private final ArrayList<PieceOnBoard> piecesOnBoard;

    public SandboxBoard() {
        this.piecesOnBoard = new ArrayList<>();
    }

    public MoveStatusCode rotatePiece(Piece piece, Orientation orientation) {
        if (!piece.getIsRotatable()) return MoveStatusCode.NonRotatablePiece;

        Point point = getPositionOfPiece(piece);
        PieceOnBoard pieceOnBoard = getPieceOnBoard(point);
        if (pieceOnBoard == null) return MoveStatusCode.PieceNotOnBoard;

        pieceOnBoard.rotatePiecesOnBoard(orientation);

        return MoveStatusCode.OK;
    }

    public MoveStatusCode placePiece(Piece piece, Orientation orientation, Point coordinate) {
        boolean isOutOfBounds = isOutOfBounds(coordinate);
        if (isOutOfBounds) return MoveStatusCode.OutOfBounds;

        Point old_coordinates = getPositionOfPiece(piece);
        boolean isPieceOnBoard = (old_coordinates != null);

        if (isPieceOnBoard) {
            if (!piece.getIsMovable()) return MoveStatusCode.TriedToMoveFixedPiece;
            removePieceAt(old_coordinates);
        }

        boolean isPositionOccupied = isOccupied(coordinate);
        if (isPositionOccupied) return MoveStatusCode.OccupiedPosition;

        piecesOnBoard.add(new PieceOnBoard(piece, orientation, coordinate));
        return MoveStatusCode.OK;
    }

    public MoveStatusCode placePiece(Piece piece, Point coordinate) {
        return placePiece(piece, new Orientation(getSettings().DEFAULT_ORIENTATION_HITBOX), coordinate);
    }

    public MoveStatusCode placePiece(Piece piece, Orientation orientation, double x, double y) {
        return placePiece(piece, orientation, new Point(x, y));
    }

    public MoveStatusCode placePiece(Piece piece, double x, double y) {
        return placePiece(piece, new Orientation(getSettings().DEFAULT_ORIENTATION_OF_PIECE), new Point(x, y));
    }

    public boolean isOutOfBounds(double x, double y) {
        return x < 0 || x >= getSettings().BOARD_LENGTH || y < 0 || y >= getSettings().BOARD_HEIGHT;
    }

    public boolean isOutOfBounds(Point point) {
        return isOutOfBounds(point.x, point.y);
    }

    public Piece findFirstPiece(Class<? extends Piece> pieceType) {
        for (PieceOnBoard pieceOnBoard : piecesOnBoard) {
            Piece piece = pieceOnBoard.piece;

            if (piece.getClass() == pieceType) return piece;
        }
        return null;
    }

    @Override
    protected void removePieceAt(Point point) {
        piecesOnBoard.remove(getPieceOnBoard(point));
    }

    @Override
    public void removePieceAt(double x, double y) {
        removePieceAt(new Point(x, y));
    }

    public List<Piece> getPiecesOnBoard() {
        List<Piece> allPieces = new ArrayList<>();
        for (PieceOnBoard pieceOnBoard : piecesOnBoard) {
            allPieces.add(pieceOnBoard.piece);
        }
        return allPieces;
    }

    public Point getPositionOfPiece(Piece piece) {

        for (PieceOnBoard pieceOnBoard : piecesOnBoard) {
            if (pieceOnBoard.piece == piece) {
                return pieceOnBoard.coordinates;
            }
        }
        return null;
    }

    public Orientation getOrientationOf(Piece piece) {

        for (PieceOnBoard pieceOnBoard : piecesOnBoard) {
            if (pieceOnBoard.piece == piece) {
                return pieceOnBoard.getOrientation();
            }
        }
        return null;
    }

    public Shape getHitboxOf(Piece piece) {

        for (PieceOnBoard pieceOnBoard : piecesOnBoard) {
            if (pieceOnBoard.piece == piece) {
                return pieceOnBoard.hitbox;
            }
        }
        return null;
    }

    private Circle getSitboxOf(Piece piece) {
        if (piece == null) {
            return null;
        }
        for (PieceOnBoard pieceOnBoard : piecesOnBoard) {
            if (pieceOnBoard.piece == piece) {
                return pieceOnBoard.sitbox;
            }
        }
        return null;
    }

    private PieceOnBoard getPieceOnBoard(double x, double y) {
        return getPieceOnBoard(new Point(x, y));
    }

    public Piece getPiece(Point point) {
        return getPiece(point.x, point.y);
    }

    public Piece getPiece(double x, double y) {
        PieceOnBoard pieceOnBoard = getPieceOnBoard(x, y);

        if (pieceOnBoard == null) return null;
        return pieceOnBoard.piece;
    }

    private PieceOnBoard getPieceOnBoard(Point coordinates) {
        for (PieceOnBoard pieceOnBoard : piecesOnBoard) {
            boolean isCoordinatesEqual = (coordinates.equals(pieceOnBoard.coordinates));
            if (isCoordinatesEqual) return pieceOnBoard;

            boolean isCoordinateWithinSitbox = pieceOnBoard.sitbox.isPointInsideShape(coordinates);

            if (isCoordinateWithinSitbox) return pieceOnBoard;
        }
        return null;
    }

    public boolean isOccupied(Point coordinate) {
        Circle sitbox = new Circle(coordinate);

        for (PieceOnBoard pieceOnBoard : piecesOnBoard) {
            boolean doSitboxesIntersect = sitbox.intersectsOnMoreThanOnePoint(pieceOnBoard.sitbox);
            if (doSitboxesIntersect) return true;
        }

        return false;
    }

    public boolean isOccupied(double x, double y) {
        return isOccupied(new Point(x, y));
    }

    public boolean isPieceHitboxHit(Point coordinates) {
        for (PieceOnBoard pieceOnBoard : piecesOnBoard) {

            Shape hitbox = pieceOnBoard.hitbox;

            boolean isCoordinateWithinHitbox = hitbox.isPointInsideShape(coordinates);

            if (isCoordinateWithinHitbox) {
                System.out.println();
            }

            if (isCoordinateWithinHitbox) return true;
        }
        return false;
    }

    public LineSegments determineHitSide(Piece piece, LaserShot laserShot) {
        Shape hitbox = getHitboxOf(piece);
        Point hitPoint = laserShot.getCoordinates();

        if (hitbox instanceof SegmentedShape) {
            return ((SegmentedShape) hitbox).getClosestSegmentFromPoint(hitPoint);
        }
        return null;
    }

    public Point getLasersFirstPosition(LaserPiece laserPiece) {
        Orientation orientation = getOrientationOf(laserPiece);
        Circle sitbox = getSitboxOf(laserPiece);

        return sitbox.findPointOnCircumference(orientation);
    }

    public Orientation[] getResultOfHit(Piece piece, LaserShot laserShot) {
        if (piece.getShape() == CIRCLE) {
            return piece.hitByLaser(SandboxMode, null, laserShot.getOrientation(), null);
        }

        LineSegments side = determineHitSide(piece, laserShot);
        return piece.hitByLaser(SandboxMode, side.getType(), laserShot.getOrientation(), side.getOrientation());

    }

    public boolean isPieceHit(LaserShot shot) {
        Piece piece = getPiece(shot.getCoordinates());

        boolean isPieceHit = isPieceHitboxHit(shot.getCoordinates());
        boolean wasPieceJustHit = (piece == shot.getMostRecentlyHitPiece());

        return isPieceHit & !wasPieceJustHit | piece instanceof Area;

    }


    private static class PieceOnBoard {
        final Point coordinates;
        private Orientation orientation;
        final Piece piece;
        Shape hitbox;
        Circle sitbox;

        public PieceOnBoard(Piece piece, Orientation orientation, Point coordinates) {
            this.coordinates = coordinates;
            this.orientation = orientation;
            this.piece = piece;
            this.hitbox = piece.createHitbox(coordinates);


            rotateHitbox(orientation);
            this.sitbox = new Circle(coordinates);
        }

        void rotatePiecesOnBoard(Orientation orientation) {
            this.orientation = new Orientation(orientation.degrees + this.orientation.degrees);
            rotateHitbox(orientation);
        }

        public void rotateHitbox(Orientation orientation) {
            hitbox.rotateShape(orientation);
        }
        public Orientation getOrientation() {
            return orientation;
        }




    }
}