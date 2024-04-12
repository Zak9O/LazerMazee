package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

import static Main.Orientation.OrientationAdd;
import static Main.Orientation.OrientationSub;

public class DoubleMirror extends Token implements Reflective {

    public DoubleMirror(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public LaserShot isHitResult(Orientation pieceOrientation, LaserShot laser) {

        return Reflect(pieceOrientation, laser);
    }

    @Override
    public LaserShot Reflect(Orientation orientationOfTheHitPiece, LaserShot laser) {

        if (orientationOfTheHitPiece.isOppositeTo(laser.getOrientation()) | orientationOfTheHitPiece.isSameAs(laser.getOrientation()))
            laser.setOrientation(OrientationAdd(laser.getOrientation(), Orientation.UP));

        else {
            laser.setOrientation(OrientationSub(laser.getOrientation(), Orientation.UP));
        }
        return laser;
    }
}
