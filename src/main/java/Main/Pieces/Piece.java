package Main.Pieces;

import Main.GameMode;
import Main.Orientations.*;
import Main.Pieces.Types.NotATokenPiece;
import Main.Pieces.Types.ReflectivePiece;
import Main.Point;
import Main.Shapes.*;
import com.fasterxml.jackson.annotation.*;

import java.util.List;

import static Main.GameMode.SandboxMode;
import static Main.Shapes.ShapeType.CIRCLE;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME)
@JsonSubTypes({
        @JsonSubTypes.Type(value = NotATokenPiece.class, name = "NotATokenPiece"),
        @JsonSubTypes.Type(value = ReflectivePiece.class, name = "ReflectivePiece"),
        @JsonSubTypes.Type(value = LaserPiece.class, name = "LaserPiece"),
        @JsonSubTypes.Type(value = Checkpoint.class, name = "Checkpoint")}
)
public abstract class Piece {

    @JsonProperty("isMovable")
    protected boolean isMovable;

    @JsonProperty("isRotatable")
    protected boolean isRotatable;

    protected GameMode mode;
    public ShapeType shape;
    public SegmentType[] sideTypes;

    public ShapeType getShape() {
        return shape;
    }

    public Piece() {
        this(true, true);
    }

    @JsonCreator
    public Piece(@JsonProperty("isMovable") boolean isMovable,
                 @JsonProperty("isRotatable") boolean isRotatable) {
        this.isMovable = isMovable;
        this.isRotatable = isRotatable;

    }


    public Orientation[] hitByLaser(GameMode mode, Orientation laserOrientation, Orientation sideOrPieceOrientation) {
        return hitByLaser(mode,null,laserOrientation,sideOrPieceOrientation);
    }
    public Orientation[] hitByLaser(GameMode mode, SegmentType segmentType, Orientation laserOrientation, Orientation sideOrPieceOrientation) {
        this.mode = mode;
        if (mode == SandboxMode) {
            return hitByLaserSandbox(segmentType, laserOrientation, sideOrPieceOrientation);
        }
        return hitByLaserStandard(sideOrPieceOrientation, laserOrientation);
    }


    public abstract Orientation[] hitByLaserStandard(Orientation laserOrientation, Orientation sideOrPieceOrientation);
    public abstract Orientation[] hitByLaserSandbox(SegmentType segmentType, Orientation laserOrientation, Orientation sideOrPieceOrientation);

    public Shape createHitbox(Point coordinate) {

        if (shape == CIRCLE) return new Circle(coordinate);
        else {

            SegmentedShape hitbox = new SegmentedShape(shape,coordinate);
            for (int i = 0; i < sideTypes.length ; i++) {

                hitbox.getSegments()[i].setType(sideTypes[i]);

            }

            return hitbox;
        }

    }

    public boolean getIsMovable() {
        return isMovable;
    }
    public boolean getIsRotatable() {
        return isRotatable;
    }
}