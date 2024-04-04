package Main.Pieces;

import Main.Laser;
import Main.Orientation;

public abstract class Piece {
    protected boolean isMovable;
    protected boolean isRotatable;

    public boolean notHitByLaserYet;

    public Piece() {
        this.isMovable = true;
        this.isRotatable = true;
        this.notHitByLaserYet = true;
    }

    public void setnotHitByLaserYet(boolean notHitByLaserYet) {
        this.notHitByLaserYet = notHitByLaserYet;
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

    public abstract Laser isHit(Orientation OrientationOfTheHitPiece, Laser laser);

}
