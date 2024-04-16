package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

public abstract class ReflectivePiece extends Piece {
    public ReflectivePiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    public ReflectivePiece() {
        super();
    }

    protected abstract LaserShot Reflect(Orientation orientationOfTheHitPiece, LaserShot laser);
}
