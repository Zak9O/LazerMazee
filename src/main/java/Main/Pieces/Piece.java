package Main.Pieces;

import Main.Orientation;

public abstract class Piece {

    protected boolean isMovable;

    protected boolean isRotatable;

    public Piece() {
        this(true, true);
    }

    public Piece(boolean isMovable, boolean isRotatable) {
        this.isMovable = isMovable;
        this.isRotatable = isRotatable;
    }

    public abstract Orientation[] hitByLaser(Orientation pieceOrientation, Orientation laserOrientation);

    public boolean isMovable() {
        return isMovable;
    }

    public boolean isRotatable() {
        return isRotatable;
    }

    public void setRotatable(boolean rotatable) {
        isRotatable = rotatable;
    }

    public void setMovable(boolean movable) {
        isMovable = movable;
    }
}