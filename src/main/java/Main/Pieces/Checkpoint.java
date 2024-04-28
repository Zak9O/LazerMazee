package Main.Pieces;

import Main.GameMode;
import Main.Orientations.*;
import Main.Shapes.SegmentType;
import Main.Shapes.ShapeType;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import static Main.GameMode.SandboxMode;
import static Main.Shapes.SegmentType.*;

public class Checkpoint extends Piece {

    @JsonCreator
    public Checkpoint(@JsonProperty("isMovable") boolean isMovable, @JsonProperty("isRotatable") boolean isRotatable) {
        super(isMovable, isRotatable);

        shape = ShapeType.RECTANGLE;
        sideTypes = new SegmentType[] { AIR, CRASH, AIR, CRASH};


    }



    public Orientation[] hitByLaserStandard(Orientation pieceOrientation, Orientation laserOrientation) {
        boolean isAligned = pieceOrientation.isOppositeTo(laserOrientation) | pieceOrientation.equals(laserOrientation);

        if (!isAligned) return null;

        return new Orientation[]{laserOrientation};
    }
    public Orientation[] hitByLaserSandbox(SegmentType segmentType, Orientation laserOrientation, Orientation sideOrientation) {

        if (segmentType == AIR) {
            System.out.println("i hit checkpoint");
            return new Orientation[] {laserOrientation};
        }
        return null;

    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Checkpoint other = (Checkpoint) obj;
        return this.getIsMovable() == other.getIsMovable() &&
                this.getIsRotatable() == other.getIsRotatable();
    }
}
