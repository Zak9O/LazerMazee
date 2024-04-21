package Main.Pieces;

import Main.Orientation;

public class CellBlocker extends NotATokenPiece {

    public CellBlocker(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Orientation[] hitByLaser(Orientation pieceOrientation, Orientation laserOrientation) {
        return new Orientation[]{laserOrientation};
    }
}
