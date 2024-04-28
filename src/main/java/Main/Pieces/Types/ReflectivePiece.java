package Main.Pieces.Types;


import Main.GameMode;
import Main.Orientations.Orientation;
import Main.Pieces.*;
import Main.Shapes.SegmentType;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import javax.security.auth.login.CredentialNotFoundException;

import static Main.GameMode.SandboxMode;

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


