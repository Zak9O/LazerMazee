package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

public class CellBlocker extends Piece {

    public CellBlocker(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public LaserShot isHitResult(Orientation pieceOrientation, LaserShot laser) {
        return null;
    }
}
