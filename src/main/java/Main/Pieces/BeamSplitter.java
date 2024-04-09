package Main.Pieces;

import Main.Laser;
import Main.Orientation;

import static Main.Orientation.OrientationAdd;
import static Main.Orientation.OrientationSub;

public class BeamSplitter extends Piece implements Reflective {
    public BeamSplitter() {
    }

    public BeamSplitter(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Laser isHitResult(Orientation orientationOfTheHitPiece, Laser laser) {

        Laser laser_second = new Laser();
        laser_second.setCoordinates(laser.getCoordinates());
        laser_second.setOrientation(laser.getOrientation());

        return Reflect(orientationOfTheHitPiece, laser_second);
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
