package Main.Pieces;

import Main.GameMode;
import Main.Orientations.*;
import Main.Shapes.SegmentType;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import static Main.GameMode.SandboxMode;
import static Main.Orientations.Orientation.Rotate90DegreesAntiClockWise;
import static Main.Orientations.Orientation.Rotate90DegreesClockWise;
import static Main.Shapes.SegmentType.REFLEXIVE;
import static Main.Shapes.SegmentType.TARGET;


public class TargetAndMirror extends ReflectivePiece {

    @JsonProperty("isTarget")
    private boolean isTarget;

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


    public TargetAndMirror(@JsonProperty("isMovable") boolean isMovable,
                           @JsonProperty("isRotatable") boolean isRotatable) {
        this(isMovable, isRotatable, false);
    }

    @JsonCreator
    public TargetAndMirror(@JsonProperty("isMovable") boolean isMovable,
                           @JsonProperty("isRotatable") boolean isRotatable,
                           @JsonProperty("isTarget") boolean isATarget) {
        super(isMovable, isRotatable);
        this.isTarget = isATarget;
        isTargetHitByLaser = false;
    }


    public Orientation[] hitByLaser(GameMode mode, Orientation laserOrientation, Orientation sideOrPieceOrientation) {
        return hitByLaser(mode, null, laserOrientation,sideOrPieceOrientation);
    }
    public Orientation[] hitByLaser(GameMode mode, SegmentType segmentType, Orientation laserOrientation, Orientation sideOrPieceOrientation) {

        super.mode = mode;
        if (mode == SandboxMode) {

            return hitByLaserSandbox(segmentType, laserOrientation, sideOrPieceOrientation);


        }
        return hitByLaserStandard(sideOrPieceOrientation, laserOrientation);
    }
    public Orientation Reflect(Orientation sideOrPiece, Orientation laserOrientation) {

        if (mode == SandboxMode) {
            return ReflectSandbox(sideOrPiece,laserOrientation);
        }
        return ReflectStandard(sideOrPiece,laserOrientation);

    }


    public Orientation[] hitByLaserStandard(Orientation pieceOrientation, Orientation laserOrientation) {
        isTargetHitByLaser = pieceOrientation.equals(laserOrientation);
        
        boolean laserHitCrashSite = pieceOrientation.degrees==((laserOrientation.degrees + 90) % 360);

        if (laserHitCrashSite) return null;
        
        if (isTargetHitByLaser) return new Orientation[0];
        
        return new Orientation[]{Reflect(pieceOrientation, laserOrientation)};
    }
    public Orientation ReflectStandard(Orientation pieceOrientation, Orientation laserOrientation) {
        boolean rotateAntiClockWise = pieceOrientation.isOppositeTo(laserOrientation);

        Orientation orientation;

        if (rotateAntiClockWise) orientation = Rotate90DegreesAntiClockWise(laserOrientation);
        else orientation = Rotate90DegreesClockWise(laserOrientation);

        return orientation;
    }



    public Orientation[] hitByLaserSandbox(SegmentType segmentType, Orientation laserOrientation, Orientation sideOrientation) {

        if (segmentType == REFLEXIVE) {

            return new Orientation[] {Reflect(sideOrientation, laserOrientation)};

        }

        if (segmentType == TARGET) {
            this.isTargetHitByLaser = true;
            return new Orientation[] {};
        }

        return null;

    }
    protected Orientation ReflectSandbox(Orientation sideOrientation, Orientation laserOrientation) {
        System.out.println("i was reflected");
        double outGoing = laserOrientation.degrees - 2 * (laserOrientation.degrees- sideOrientation.degrees);

        return new Orientation((outGoing + 360) % 360);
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

