package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

public class Checkpoint extends Piece {

    public Checkpoint(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public LaserShot[] hitByLaser(Orientation pieceOrientation, LaserShot laser) {
        isHitByLaser = true;
        boolean isAligned = pieceOrientation.isOppositeTo(laser.getOrientation()) | pieceOrientation==laser.getOrientation();

        laser.setHasCrashed(!isAligned);
        
        return new LaserShot[]{laser};
    }
}
