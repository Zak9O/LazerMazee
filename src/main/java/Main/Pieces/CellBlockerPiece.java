package Main.Pieces;

import Main.Laser;
import Main.Orientation;

public class CellBlockerPiece extends Piece {
    public CellBlockerPiece() {
    }

    public CellBlockerPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Laser isHit(Orientation OrientationOfTheHitPiece, Laser laser) {
        return null;
    }
}
