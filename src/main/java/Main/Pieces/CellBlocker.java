package Main.Pieces;

import Main.Laser;
import Main.Orientation;

public class CellBlocker extends Piece {
    public CellBlocker() {
    }

    public CellBlocker(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Laser isHitResult(Orientation OrientationOfTheHitPiece, Laser laser) {
        return null;
    }
}
