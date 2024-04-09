package Main.Pieces;

import Main.Laser;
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
    public Laser isHitResult(Orientation orientationOfTheHitPiece, Laser laser) {

        if (orientationOfTheHitPiece.isOppositeTo(laser.getOrientation()) | orientationOfTheHitPiece.isSameAs(laser.getOrientation()))
            laser.setDidICrash(false);

        else {
            crash(laser);
        }
        return laser;
    }

    @Override
    public void crash(Laser laser) {
        laser.setDidICrash(true);

    }
}
