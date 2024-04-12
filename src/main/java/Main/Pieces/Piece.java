package Main.Pieces;

import Main.MoveStatusCode;
import Main.Orientation;

public abstract class Piece {
    protected boolean isMovable;
    protected boolean isRotatable;

    public Piece() {
        this.isMovable = true;
        this.isRotatable = true;
    }

    public Piece(boolean isMovable, boolean isRotatable) {
        this.isMovable = isMovable;
        this.isRotatable = isRotatable;
    }

    public boolean isMovable() {
        return isMovable;
    }

    public boolean isRotatable() {
        return isRotatable;
    }



}
