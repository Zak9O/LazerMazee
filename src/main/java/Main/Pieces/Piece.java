package Main.Pieces;

import Main.Orientation;

public abstract class Piece {
    protected boolean isMovable;
    protected boolean isRotatable;
    protected Orientation orientation;
    
    public Piece() {
        this.isMovable = true;
        this.isRotatable = true;
        this.orientation = Orientation.DOWN;
    }

    public Piece(boolean isMovable, boolean isRotatable, Orientation orientation) {
        this.isMovable = isMovable; this.isRotatable = isRotatable; this.orientation = orientation;
    }

    public Piece(boolean isMovable, boolean isRotatable) {
        this(isMovable, isRotatable, Orientation.DOWN);
    }

    public boolean isMovable() {
        return isMovable;
    }

    public boolean isRotatable() {
        return isRotatable;
    }
}
