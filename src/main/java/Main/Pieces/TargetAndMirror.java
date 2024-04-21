package Main.Pieces;

import Main.Orientation;

import static Main.Orientation.Rotate90DegreesAntiClockWise;
import static Main.Orientation.Rotate90DegreesClockWise;

public class TargetAndMirror extends ReflectivePiece {

    private boolean isATarget;

    public void resetIsTargetHitByLaser() {
        isTargetHitByLaser = false;
    }

    public boolean isTargetHitByLaser() {
        return isTargetHitByLaser;
    }

    public boolean isTarget() {
        return isATarget;
    }

    private boolean isTargetHitByLaser;

    public TargetAndMirror() {
        super();
    }

    public TargetAndMirror(boolean isMovable, boolean isRotatable) {
        this(isMovable, isRotatable, false);
    }

    public TargetAndMirror(boolean isMovable, boolean isRotatable, boolean isATarget) {
        super(isMovable, isRotatable);
        this.isATarget = isATarget;
        isTargetHitByLaser = false;
    }

    @Override
    public Orientation[] hitByLaser(Orientation pieceOrientation, Orientation laserOrientation) {
        isTargetHitByLaser = pieceOrientation == laserOrientation;
        
        boolean laserHitCrashSite = pieceOrientation.degrees == laserOrientation.degrees + 90;

        if (laserHitCrashSite) return null;
        
        if (isTargetHitByLaser) return new Orientation[0];
        
        return new Orientation[]{Reflect(pieceOrientation, laserOrientation)};
    }

    @Override
    public Orientation Reflect(Orientation pieceOrientation, Orientation laserOrientation) {
        boolean rotateAntiClockWise = pieceOrientation.isOppositeTo(laserOrientation);

        Orientation orientation;

        if (rotateAntiClockWise) orientation = Rotate90DegreesAntiClockWise(laserOrientation);
        else orientation = Rotate90DegreesClockWise(laserOrientation);

        return orientation;
    }
}

