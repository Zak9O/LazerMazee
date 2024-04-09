package Main.Pieces;

import Main.Laser;
import Main.Orientation;

public class LaserPiece extends Piece implements Crashable {
    
    public LaserPiece() {

    }

    public LaserPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Laser isHitResult(Orientation OrientationOfTheHitPiece, Laser laser) {

        crash(laser);

        return laser;

    }

    @Override
    public void crash(Laser laser) {
        laser.setDidICrash(true);

    }
}
