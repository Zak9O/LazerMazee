package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

import static Main.Orientation.OrientationAdd;
import static Main.Orientation.OrientationSub;

public class Checkpoint extends Token implements Crashable {

    public Checkpoint(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public LaserShot isHitResult(Orientation pieceOrientation, LaserShot laser) {

        if (pieceOrientation.isOppositeTo(laser.getOrientation()) | pieceOrientation.isSameAs(laser.getOrientation()))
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
