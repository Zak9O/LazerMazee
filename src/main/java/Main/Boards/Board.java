package Main.Boards;

import Main.Orientations.*;
import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;
import Main.Point;
import Main.MoveStatusCode;
import Main.Verifier.LaserShot;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import java.util.List;


@JsonTypeInfo(use = JsonTypeInfo.Id.NAME)
@JsonSubTypes({
        @JsonSubTypes.Type(value = StandardBoard.class, name = "StandardBoard"),
        @JsonSubTypes.Type(value = SandboxBoard.class, name = "SandboxBoard")}
)
public abstract class Board {


    //TODO CHANGE 270 TO CONSTANT
    public final static Orientation DEFAULT_ORIENTATION = new Orientation(270);

    protected abstract boolean isOutOfBounds(double x, double y);

    public abstract boolean isOutOfBounds(Point point);

    protected abstract boolean isOccupied(double x, double y);

    public abstract boolean isOccupied(Point point);

    public abstract List<Piece> getPiecesOnBoard();

    public abstract MoveStatusCode placePiece(Piece piece, Orientation orientation, double x, double y);
    
    public MoveStatusCode placePiece(Piece piece, Orientation orientation, Point point) {
        return placePiece(piece, orientation, point.x, point.y);
    }

    public abstract MoveStatusCode rotatePiece(Piece piece, Orientation orientation);

    public abstract MoveStatusCode placePiece(Piece piece, double x, double y);

    public MoveStatusCode placePiece(Piece piece, Point point) {
        return placePiece(piece, point.x, point.y);
    }

    public abstract Point getPositionOfPiece(Piece piece);

    public abstract Piece findFirstPiece(Class<? extends Piece> pieceType);

    protected abstract void removePieceAt(Point point);

    public abstract void removePieceAt(double x, double y);

    public abstract Piece getPiece(double x, double y);

    public abstract Piece getPiece(Point point);

    public abstract Orientation getOrientationOf(Piece piece);

    public abstract Point getLasersFirstPosition(LaserPiece laserPiece);

    public abstract boolean isPieceHit(LaserShot laserShot);

    public abstract Orientation[] getResultOfHit(Piece piece, LaserShot laserShot);
}
