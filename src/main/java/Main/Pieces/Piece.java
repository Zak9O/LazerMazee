package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

import java.util.List;

public abstract class Piece {
    
    protected boolean isMovable;
    
    protected boolean isRotatable;

    protected boolean isHitByLaser;
    
    public Piece() {
        this(true, true);
    }

    public Piece(boolean isMovable, boolean isRotatable) {
        this.isMovable = isMovable;
        this.isRotatable = isRotatable;
        this.isHitByLaser = false;
    }

    public abstract LaserShot[] hitByLaser(Orientation pieceOrientation, LaserShot laser);

    public boolean isHitByLaser() {
        return isHitByLaser;
    }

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