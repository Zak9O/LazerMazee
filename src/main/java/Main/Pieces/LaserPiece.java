package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

public class LaserPiece extends Piece implements Crashable {
    
    public LaserPiece() {

    }

    public LaserPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public LaserShot isHitResult(Orientation OrientationOfTheHitPiece, LaserShot laser) {

        crash(laser);

        return laser;

    }

    @Override
    public void crash(LaserShot laser) {
        laser.setDidICrash(true);

    }
}
