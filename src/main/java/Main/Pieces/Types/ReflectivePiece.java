package Main.Pieces.Types;


import Main.Orientations.Orientation;
import Main.Pieces.*;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import static Main.GameModes.SandboxMode;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME)
@JsonSubTypes({
        @JsonSubTypes.Type(value = BeamSplitter.class, name = "BeamSplitter"),
        @JsonSubTypes.Type(value = DoubleMirror.class, name = "DoubleMirror"),
        @JsonSubTypes.Type(value = TargetAndMirror.class, name = "TargetAndMirror")}
)

public abstract class ReflectivePiece extends Piece {

    public ReflectivePiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    public Orientation reflect (Orientation sideOrPieceOrientation, Orientation laserOrientation){

        if (mode == SandboxMode) {
            return reflectSandbox(sideOrPieceOrientation, laserOrientation);
        }
        return reflectStandard(sideOrPieceOrientation, laserOrientation);
    }

    public abstract Orientation reflectSandbox(Orientation sideOrPieceOrientation, Orientation laserOrientation);
    public abstract Orientation reflectStandard(Orientation sideOrPieceOrientation, Orientation laserOrientation);


}


