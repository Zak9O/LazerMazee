package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

import java.util.ArrayList;
import java.util.List;

public class CellBlocker extends NotATokenPiece {

    public CellBlocker(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public LaserShot[] hitByLaser(Orientation pieceOrientation, LaserShot laser) {
        isHitByLaser = true;
        return new LaserShot[] {laser};
    }
}
