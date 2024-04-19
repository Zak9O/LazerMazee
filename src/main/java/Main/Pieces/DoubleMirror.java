package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

import static Main.Orientation.Rotate90DegreesAntiClockWise;
import static Main.Orientation.Rotate90DegreesClockWise;

public class DoubleMirror extends ReflectivePiece {

    public DoubleMirror(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public LaserShot[] hitByLaser(Orientation pieceOrientation, LaserShot laser) {
        isHitByLaser = true;
        LaserShot reflectedLaserShot = Reflect(pieceOrientation, laser);
        return new LaserShot[]{reflectedLaserShot};
    }

    @Override
    public LaserShot Reflect(Orientation orientationOfTheHitPiece, LaserShot laser) {

        boolean shouldReflectAntiClockwise = orientationOfTheHitPiece.isOppositeTo(laser.getOrientation()) | orientationOfTheHitPiece == laser.getOrientation();

        if (shouldReflectAntiClockwise)
            laser.setOrientation(Rotate90DegreesAntiClockWise(laser.getOrientation()));
        else
            laser.setOrientation(Rotate90DegreesClockWise(laser.getOrientation()));
       
        return laser;
    }
}
