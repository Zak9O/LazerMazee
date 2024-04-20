package Main.Pieces;

import Main.Orientation;

public class Checkpoint extends Piece {

    public Checkpoint(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Orientation[] hitByLaser(Orientation pieceOrientation, Orientation laserOrientation) {
        boolean isAligned = pieceOrientation.isOppositeTo(laserOrientation) | pieceOrientation == laserOrientation;

        if (!isAligned) return null;

        return new Orientation[]{laserOrientation};
    }
}
