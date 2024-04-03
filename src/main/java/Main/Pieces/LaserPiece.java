package Main.Pieces;

import Main.Laser;
import Main.Orientation;

public class LaserPiece extends Piece {
    
    public LaserPiece() {

    }

    public LaserPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Laser isHit(Orientation OrientationOfTheHitPiece, Laser laser) {
        return null;
    }

}
