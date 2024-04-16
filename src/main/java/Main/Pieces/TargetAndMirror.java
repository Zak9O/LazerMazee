package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

import static Main.Orientation.Rotate90DegreesAntiClockWise;
import static Main.Orientation.Rotate90DegreesClockWise;

public class TargetAndMirror extends ReflectivePiece {

    private boolean isATarget;

    public boolean isTargetHitByLaser() {
        return isTargetHitByLaser;
    }

    public boolean isATarget() {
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
    public LaserShot[] hitByLaser(Orientation pieceOrientation, LaserShot laser) {
        isHitByLaser = true;
        isTargetHitByLaser = pieceOrientation == laser.getOrientation();
        
        boolean laserHitCrashSite = pieceOrientation.degrees == laser.getOrientation().degrees + 90;

        if (laserHitCrashSite) {
            laser.setHasCrashed(true);
        } else {
            laser = Reflect(pieceOrientation, laser);
        }

        return new LaserShot[]{laser};
    }

    @Override
    public LaserShot Reflect(Orientation orientationOfTheHitPiece, LaserShot laser) {
        boolean rotateAntiClockWise = orientationOfTheHitPiece.isOppositeTo(laser.getOrientation());
        
        if (rotateAntiClockWise)
            laser.setOrientation(Rotate90DegreesAntiClockWise(laser.getOrientation()));
        else {
            laser.setOrientation(Rotate90DegreesClockWise(laser.getOrientation()));
        }
        
        return laser;
    }

}

