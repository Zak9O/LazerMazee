package Main.Pieces;

import Main.Orientations.Orientation;
import Main.Orientations.*;
import Main.Pieces.Types.ReflectivePiece;
import Main.Shapes.SegmentType;
import Main.Shapes.ShapeType;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import static Main.Orientations.Orientation.Rotate90DegreesAntiClockWise;
import static Main.Orientations.Orientation.Rotate90DegreesClockWise;
import static Main.Settings.getSettings;
import static Main.Orientations.Orientation.Rotate90DegreesAntiClockWise;
import static Main.Orientations.Orientation.Rotate90DegreesClockWise;
import static Main.Shapes.SegmentType.*;


public class TargetAndMirror extends ReflectivePiece {

    @JsonProperty("isTarget")
    private boolean isTarget;


    public TargetAndMirror(@JsonProperty("isMovable") boolean isMovable, @JsonProperty("isRotatable") boolean isRotatable) {
        this(isMovable, isRotatable, false);

    }
    @JsonCreator
    public TargetAndMirror(@JsonProperty("isMovable") boolean isMovable, @JsonProperty("isRotatable") boolean isRotatable, @JsonProperty("isTarget") boolean isATarget) {
        super(isMovable, isRotatable);
        this.isTarget = isATarget;
        isTargetHitByLaser = false;

        shape = ShapeType.TRIANGLE;
        sideTypes = new SegmentType[] { TARGET, CRASH, REFLEXIVE};

    }




    public void resetIsTargetHitByLaser() {
        isTargetHitByLaser = false;
    }

    @JsonIgnore
    public boolean isTargetHitByLaser() {
        return isTargetHitByLaser;
    }

    public boolean getIsTarget() {
        return isTarget;
    }
    @JsonIgnore
    private boolean isTargetHitByLaser;


    public Orientation[] hitByLaserStandard(Orientation pieceOrientation, Orientation laserOrientation) {
        isTargetHitByLaser = pieceOrientation.equals(laserOrientation);

        boolean laserHitCrashSite = Math.abs(pieceOrientation.degrees - ((laserOrientation.degrees + 90) % 360)) < getSettings().TOLERENCE;

        if (laserHitCrashSite) return null;

        if (isTargetHitByLaser) return new Orientation[0];

        return new Orientation[]{reflectStandard(pieceOrientation, laserOrientation)};
    }
    public Orientation[] hitByLaserSandbox(SegmentType segmentType,  Orientation sideOrientation, Orientation laserOrientation) {

        if (segmentType == REFLEXIVE) {
            return new Orientation[]{reflectSandbox(sideOrientation, laserOrientation)};
        }

        if (segmentType == TARGET) {
            this.isTargetHitByLaser = true;
            return new Orientation[]{};
        }

        return null;

    }




    public Orientation reflectSandbox(Orientation sideOrientation, Orientation laserOrientation) {
        double outGoing = laserOrientation.degrees - 2 * (laserOrientation.degrees - sideOrientation.degrees);

        return new Orientation((outGoing + 360) % 360);
    }
    public Orientation reflectStandard(Orientation pieceOrientation, Orientation laserOrientation) {
        boolean rotateAntiClockWise = pieceOrientation.isOppositeTo(laserOrientation);

        Orientation orientation;

        if (rotateAntiClockWise) orientation = Rotate90DegreesAntiClockWise(laserOrientation);
        else orientation = Rotate90DegreesClockWise(laserOrientation);

        return orientation;
    }

    @Override
    public int hashCode() {
        int result = 7;
        int c1,c2,c3;
        c1 = this.isTarget ? 0 : 1;
        c2 = this.isMovable ? 0 : 1;
        c3 = this.isRotatable ? 0 : 1;
        result = 37*result* (c1+c2+c3);
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        TargetAndMirror other = (TargetAndMirror) obj;
        return this.getIsMovable() == other.getIsMovable() &&
                this.getIsRotatable() == other.getIsRotatable() &&
                this.getIsTarget() == other.getIsTarget();
    }
}

