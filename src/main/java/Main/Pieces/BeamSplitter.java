package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

import java.util.ArrayList;
import java.util.List;

import static Main.Orientation.Rotate90DegreesAntiClockWise;
import static Main.Orientation.Rotate90DegreesClockWise;

public class BeamSplitter extends ReflectivePiece {

    public BeamSplitter(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public LaserShot[] hitByLaser(Orientation pieceOrientation, LaserShot laser) {
        isHitByLaser = true;
        
        LaserShot laserShot2 = new LaserShot(laser.getCoordinates(), laser.getOrientation());

        LaserShot reflectedLaser = Reflect(pieceOrientation, laserShot2);

        return new LaserShot[]{laser, reflectedLaser};
    }

    @Override
    protected LaserShot Reflect(Orientation orientationOfTheHitPiece, LaserShot laser) {
        if (orientationOfTheHitPiece.isOppositeTo(laser.getOrientation()) | orientationOfTheHitPiece==laser.getOrientation())
            laser.setOrientation(Rotate90DegreesAntiClockWise(laser.getOrientation()));
        else {
            laser.setOrientation(Rotate90DegreesClockWise(laser.getOrientation()));
        }
        return laser;
    }
}
