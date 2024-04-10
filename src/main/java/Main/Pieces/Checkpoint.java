package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

import static Main.Orientation.OrientationAdd;
import static Main.Orientation.OrientationSub;

public class Checkpoint extends Piece implements Crashable {
    public Checkpoint() {
    }

    public Checkpoint(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public LaserShot isHitResult(Orientation orientationOfTheHitPiece, LaserShot laser) {

        if (orientationOfTheHitPiece.isOppositeTo(laser.getOrientation()) | orientationOfTheHitPiece.isSameAs(laser.getOrientation()))
            laser.setDidICrash(false);

        else {
            crash(laser);
        }
        return laser;
    }

    @Override
    public void crash(LaserShot laser) {
        laser.setDidICrash(true);

    }
}
