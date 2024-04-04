package Main.Pieces;

import Main.Laser;
import Main.Orientation;

public abstract class ReflectivePiece extends Piece {

    public ReflectivePiece(boolean isMovable, boolean isRotatable) {
    }

    public ReflectivePiece() {

    }

    public abstract Laser Reflect(Orientation orientationOfTheHitPiece, Laser laser);
}
