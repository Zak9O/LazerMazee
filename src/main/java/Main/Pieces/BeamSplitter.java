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
import static Main.Shapes.SegmentType.CRASH;
import static Main.Shapes.SegmentType.REFLEXIVE;


public class BeamSplitter extends ReflectivePiece {
    @JsonCreator
    public BeamSplitter(@JsonProperty("isMovable") boolean isMovable, @JsonProperty("isRotatable") boolean isRotatable) {
        super(isMovable, isRotatable);

        shape = ShapeType.RECTANGLE;
        sideTypes = new SegmentType[] { REFLEXIVE, CRASH, REFLEXIVE, CRASH};
    }



    public Orientation[] hitByLaserSandbox(SegmentType segmentType, Orientation laserOrientation, Orientation sideOrientation) {
        if (segmentType == REFLEXIVE) {
            System.out.println("laser was split");
            return new Orientation[]{reflectSandbox(sideOrientation, laserOrientation), laserOrientation};
        }
        return null;
    }

    public Orientation reflectSandbox(Orientation sideOrientation, Orientation laserOrientation) {
        double outGoing = laserOrientation.degrees - 2 * (laserOrientation.degrees - sideOrientation.degrees);
        return new Orientation((outGoing + 360) % 360);
    }

    public Orientation[] hitByLaserStandard(Orientation pieceOrientation, Orientation laserOrientation) {
        return new Orientation[]{reflectStandard(pieceOrientation, laserOrientation), laserOrientation};
    }
    public Orientation reflectStandard(Orientation pieceOrientation, Orientation laserOrientation) {
        Orientation orientation;
        if (pieceOrientation.isOppositeTo(laserOrientation) | pieceOrientation.equals(laserOrientation))
            orientation = Rotate90DegreesAntiClockWise(laserOrientation);
        else {
            orientation = Rotate90DegreesClockWise(laserOrientation);
        }
        return orientation;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        BeamSplitter other = (BeamSplitter) obj;
        return this.getIsMovable() == other.getIsMovable() && this.getIsRotatable() == other.getIsRotatable();
    }
}
