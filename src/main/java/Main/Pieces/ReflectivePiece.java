package Main.Pieces;

import Main.Orientation;
import com.fasterxml.jackson.annotation.*;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY)
@JsonSubTypes({
        @JsonSubTypes.Type(value = DoubleMirror.class, name = "DoubleMirror"),
        @JsonSubTypes.Type(value = TargetAndMirror.class, name = "TargetAndMirror"),
        @JsonSubTypes.Type(value = BeamSplitter.class, name = "BeamSplitter") }
)

public abstract class ReflectivePiece extends Piece {
    @JsonCreator
    public ReflectivePiece(@JsonProperty("isMovable") boolean isMovable,@JsonProperty("isRotatable") boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    public ReflectivePiece() {
        super();
    }

    protected abstract Orientation Reflect(Orientation pieceOrientation, Orientation laserOrientation);
}
