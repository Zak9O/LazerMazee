package Main.Pieces;

import Main.Orientation;
import com.fasterxml.jackson.annotation.*;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY)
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

    public Piece() {
        this(true, true);
    }

    @JsonCreator
    public Piece(@JsonProperty("isMovable") boolean isMovable,
                 @JsonProperty("isRotatable") boolean isRotatable) {
        this.isMovable = isMovable;
        this.isRotatable = isRotatable;
    }

    public abstract Orientation[] hitByLaser(Orientation pieceOrientation, Orientation laserOrientation);

    public boolean getIsMovable() {
        return isMovable;
    }

    public boolean getIsRotatable() {
        return isRotatable;
    }

}