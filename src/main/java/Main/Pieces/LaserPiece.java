package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

public class LaserPiece extends NotATokenPiece {

    public LaserPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    public LaserPiece() {
        super();
    }

    @Override
    public LaserShot[] hitByLaser(Orientation pieceOrientation, LaserShot laser) {
        laser.setHasCrashed(true);
        return new LaserShot[] {laser};
    }
}
