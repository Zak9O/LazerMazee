package Main.Pieces;

import Main.Orientation;

public abstract class ReflectivePiece extends Piece {
    public ReflectivePiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    public ReflectivePiece() {
        super();
    }

    protected abstract Orientation Reflect(Orientation pieceOrientation, Orientation laserOrientation);
}
