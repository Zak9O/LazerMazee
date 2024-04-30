package Model.Boards;

import static Model.GameEngine.GameModes.SandboxMode;
import static Model.Settings.*;
import static Model.Shapes.ShapeType.Circle;

import Model.Orientations.Orientation;
import Model.Pieces.LaserPiece;
import Model.Pieces.Piece;
import Model.Pieces.PieceBuilder;
import Model.Pieces.Types.Area;
import Model.Shapes.*;
import Model.Verifier.LaserShot;
import java.util.ArrayList;
import java.util.List;

public class SandboxBoard extends Board {

  private final List<SandboxBoard.PieceOnBoard> board;

  public SandboxBoard() {
    this.board = new ArrayList<>();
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

    board.add(new PieceOnBoard(piece, orientation, coordinate));
    return MoveStatusCode.OK;
  }

  public MoveStatusCode placePiece(Piece piece, Point coordinate) {
    return placePiece(piece, new Orientation(getSettings().DEFAULT_ORIENTATION_HITBOX), coordinate);
  }

  public MoveStatusCode placePiece(Piece piece, Orientation orientation, double x, double y) {
    return placePiece(piece, orientation, new Point(x, y));
  }

  public MoveStatusCode placePiece(Piece piece, double x, double y) {
    return placePiece(
        piece, new Orientation(getSettings().DEFAULT_ORIENTATION_OF_PIECE), new Point(x, y));
  }

  @Override
  public boolean isOutOfBounds(double x, double y) {
    return x < 0 || x >= getSettings().BOARD_LENGTH || y < 0 || y >= getSettings().BOARD_HEIGHT;
  }

  public boolean isOutOfBounds(Point point) {
    return isOutOfBounds(point.x, point.y);
  }

  public Piece findFirstPiece(Class<? extends Piece> pieceType) {
    for (PieceOnBoard pieceOnBoard : board) {
      Piece piece = pieceOnBoard.piece;

      if (piece.getClass() == pieceType) return piece;
    }
    return null;
  }

  @Override
  public void removePieceAt(Point point) {
    board.remove(getPieceOnBoard(point));
  }

  @Override
  public void removePieceAt(double x, double y) {
    removePieceAt(new Point(x, y));
  }

  public List<Piece> getPiecesOnBoard() {
    List<Piece> allPieces = new ArrayList<>();
    for (PieceOnBoard pieceOnBoard : board) {
      allPieces.add(pieceOnBoard.piece);
    }
    return allPieces;
  }

  public Point getPositionOfPiece(Piece piece) {

    for (PieceOnBoard pieceOnBoard : board) {
      if (pieceOnBoard.piece == piece) {
        return pieceOnBoard.coordinates;
      }
    }
    return null;
  }

  public Orientation getOrientationOf(Piece piece) {

    for (PieceOnBoard pieceOnBoard : board) {
      if (pieceOnBoard.piece == piece) {
        return pieceOnBoard.getOrientation();
      }
    }
    return null;
  }

  public Shape getHitboxOf(Piece piece) {

    for (PieceOnBoard pieceOnBoard : board) {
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
    for (PieceOnBoard pieceOnBoard : board) {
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
    for (PieceOnBoard pieceOnBoard : board) {
      boolean isCoordinatesEqual = (coordinates.equals(pieceOnBoard.coordinates));
      if (isCoordinatesEqual) return pieceOnBoard;

      boolean isCoordinateWithinSitbox = pieceOnBoard.sitbox.isPointInsideShape(coordinates);

      if (isCoordinateWithinSitbox) return pieceOnBoard;
    }
    return null;
  }

  @Override
  public boolean isOccupied(Point coordinate) {
    Circle sitbox = new Circle(coordinate);

    for (PieceOnBoard pieceOnBoard : board) {
      boolean doSitboxesIntersect = sitbox.intersectsOnMoreThanOnePoint(pieceOnBoard.sitbox);
      if (doSitboxesIntersect) return true;
    }

    return false;
  }

  @Override
  public boolean isOccupied(double x, double y) {
    return isOccupied(new Point(x, y));
  }

  public boolean isPieceHitboxHit(Point coordinates) {
    for (PieceOnBoard pieceOnBoard : board) {

      Shape hitbox = pieceOnBoard.hitbox;

      boolean isCoordinateWithinHitbox = hitbox.isPointInsideShape(coordinates);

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
    if (piece.getShape() == Circle) {
      return piece.hitByLaser(SandboxMode, null, null, laserShot.getOrientation());
    }

    LineSegments side = determineHitSide(piece, laserShot);
    return piece.hitByLaser(
        SandboxMode, side.getType(), side.getOrientation(), laserShot.getOrientation());
  }

  public boolean isPieceHit(LaserShot shot) {
    Piece piece = getPiece(shot.getCoordinates());

    boolean isPieceHit = isPieceHitboxHit(shot.getCoordinates());
    boolean wasPieceJustHit = (piece == shot.getMostRecentlyHitPiece());

    return isPieceHit & !wasPieceJustHit | piece instanceof Area;
  }

  private static class PieceOnBoard {
    private final Point coordinates;
    private final Piece piece;
    private final Shape hitbox;
    private final Circle sitbox;
    private Orientation orientation;

    PieceOnBoard(Piece piece, Orientation orientation, Point coordinates) {
      this.coordinates = coordinates;
      this.orientation = orientation;

      PieceBuilder builder = new PieceBuilder();
      this.piece = piece;
      this.hitbox =
          builder.createHitbox(coordinates, piece.getShape(), piece.getSideTypes(), orientation);
      this.sitbox = builder.createSitbox(coordinates);
    }

    private void rotatePiecesOnBoard(Orientation orientation) {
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
