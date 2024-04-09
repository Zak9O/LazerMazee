package Main.Pieces;

import Main.Laser;
import Main.Orientation;

import static Main.Orientation.OrientationAdd;
import static Main.Orientation.OrientationSub;

public class DoubleMirror extends Piece implements Reflective {
    public DoubleMirror() {
    }

    public DoubleMirror(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Laser isHitResult(Orientation orientationOfTheHitPiece, Laser laser) {

        return Reflect(orientationOfTheHitPiece, laser);
    }

    @Override
    public Laser Reflect(Orientation orientationOfTheHitPiece, Laser laser) {

        if (orientationOfTheHitPiece.isOppositeTo(laser.getOrientation()) | orientationOfTheHitPiece.isSameAs(laser.getOrientation()))
            laser.setOrientation(OrientationAdd(laser.getOrientation(), Orientation.UP));

        else {
            laser.setOrientation(OrientationSub(laser.getOrientation(), Orientation.UP));
        }
        return laser;
    }
}
