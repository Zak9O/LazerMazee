package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

public class CellBlocker extends Piece {
    public CellBlocker() {
    }

    public CellBlocker(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public LaserShot isHitResult(Orientation OrientationOfTheHitPiece, LaserShot laser) {
        return null;
    }
}
