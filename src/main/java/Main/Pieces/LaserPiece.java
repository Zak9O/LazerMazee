package Main.Pieces;

import Main.Orientation;

public class LaserPiece extends NotATokenPiece {

    public LaserPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    public LaserPiece() {
        super();
    }

    @Override
    public Orientation[] hitByLaser(Orientation pieceOrientation, Orientation laserOrientation) {
        return new Orientation[0];
    }
}
