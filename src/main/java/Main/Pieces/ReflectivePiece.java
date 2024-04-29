package Main.Pieces;

import Main.Orientations.Orientation;
import com.fasterxml.jackson.annotation.*;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME)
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



    protected abstract Orientation reflectStandard(Orientation SideOrPieceOrientation, Orientation laserOrientation);
    protected abstract Orientation reflectSandbox(Orientation SideOrPieceOrientation, Orientation laserOrientation);
}
