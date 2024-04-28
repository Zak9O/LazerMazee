package Main.Pieces;

import Main.GameMode;
import Main.Orientations.*;
import Main.Shapes.SegmentType;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;


import static Main.GameMode.SandboxMode;
import static Main.Orientations.Orientation.Rotate90DegreesAntiClockWise;
import static Main.Orientations.Orientation.Rotate90DegreesClockWise;
import static Main.Shapes.SegmentType.REFLEXIVE;

public class DoubleMirror extends ReflectivePiece {
    @JsonCreator
    public DoubleMirror(@JsonProperty("isMovable") boolean isMovable, @JsonProperty("isRotatable") boolean isRotatable) {
        super(isMovable, isRotatable);
    }



    public Orientation[] hitByLaser(GameMode mode, Orientation laserOrientation, Orientation sideOrPieceOrientation) {
        return hitByLaser(mode,  null, laserOrientation,sideOrPieceOrientation);
    }
    public Orientation[] hitByLaser(GameMode mode, SegmentType segmentType, Orientation laserOrientation, Orientation sideOrPieceOrientation) {

        super.mode = mode;
        if (mode == SandboxMode) {
            return hitByLaserSandbox(segmentType, laserOrientation, sideOrPieceOrientation);
        }
        return hitByLaserStandard(sideOrPieceOrientation, laserOrientation);
    }

    public Orientation[] hitByLaserSandbox(SegmentType segmentType, Orientation laserOrientation, Orientation sideOrientation) {

        if (segmentType== REFLEXIVE) {

            Orientation[] list = new Orientation[] {Reflect(sideOrientation, laserOrientation)};
            return list;
        }
        return null;
    }
    public Orientation[] hitByLaserStandard(Orientation pieceOrientation, Orientation laserOrientation) {
        return new Orientation[]{Reflect(pieceOrientation, laserOrientation)};
    }


    public Orientation Reflect(Orientation sideOrPiece, Orientation laserOrientation) {

        if (mode == SandboxMode) {
            return ReflectSandbox(sideOrPiece,laserOrientation);
        }
        return ReflectStandard(sideOrPiece,laserOrientation);

    }


    protected Orientation ReflectSandbox(Orientation sideOrientation, Orientation laserOrientation) {

        System.out.println("i reflected");
        double outGoing = laserOrientation.degrees - 2 * (laserOrientation.degrees- sideOrientation.degrees);

        return new Orientation((outGoing + 360) % 360);
    }

    protected Orientation ReflectStandard(Orientation pieceOrientation, Orientation laserOrientation) {
        boolean shouldReflectAntiClockwise = pieceOrientation.isOppositeTo(laserOrientation) | pieceOrientation.equals(laserOrientation);

        Orientation reflectedOrientation;

        if (shouldReflectAntiClockwise)
            reflectedOrientation = Rotate90DegreesAntiClockWise(laserOrientation);
        else
            reflectedOrientation = Rotate90DegreesClockWise(laserOrientation);

        return reflectedOrientation;

    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        DoubleMirror other = (DoubleMirror) obj;
        return this.getIsMovable() == other.getIsMovable() &&
                this.getIsRotatable() == other.getIsRotatable();
    }

}
