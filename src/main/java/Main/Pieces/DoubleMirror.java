package Main.Pieces;

import Main.GameMode;
import Main.Orientations.*;
import Main.Pieces.Types.ReflectivePiece;
import Main.Shapes.SegmentType;
import Main.Shapes.ShapeType;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;


import static Main.GameMode.SandboxMode;
import static Main.Orientations.Orientation.Rotate90DegreesAntiClockWise;
import static Main.Orientations.Orientation.Rotate90DegreesClockWise;
import static Main.Shapes.SegmentType.*;

public class DoubleMirror extends ReflectivePiece {
    @JsonCreator
    public DoubleMirror(@JsonProperty("isMovable") boolean isMovable, @JsonProperty("isRotatable") boolean isRotatable) {
        super(isMovable, isRotatable);

        shape = ShapeType.RECTANGLE;
        sideTypes = new SegmentType[] { REFLEXIVE, CRASH, REFLEXIVE, CRASH};

    }


    public Orientation[] hitByLaserSandbox(SegmentType segmentType, Orientation laserOrientation, Orientation sideOrientation) {

        if (segmentType== REFLEXIVE) {

            return new Orientation[] {reflectSandbox(sideOrientation, laserOrientation)};
        }
        return null;
    }
    public Orientation[] hitByLaserStandard(Orientation pieceOrientation, Orientation laserOrientation) {
        return new Orientation[]{reflectStandard(pieceOrientation, laserOrientation)};
    }

    public Orientation reflectSandbox(Orientation sideOrientation, Orientation laserOrientation) {

        double outGoing = laserOrientation.degrees - 2 * (laserOrientation.degrees- sideOrientation.degrees);

        return new Orientation((outGoing + 360) % 360);
    }
    public Orientation reflectStandard(Orientation pieceOrientation, Orientation laserOrientation) {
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
