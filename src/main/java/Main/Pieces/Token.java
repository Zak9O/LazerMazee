package Main.Pieces;

import Main.LaserShot;
import Main.Orientation;

public abstract class Token extends Piece {
    public Token() {
        this.isHitByLaser = false;
    }

    public Token(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
        this.isHitByLaser = false;
    }

    public boolean isHitByLaser() {
        return isHitByLaser;
    }

    public void setHitByLaser(boolean hitByLaser) {
        isHitByLaser = hitByLaser;
    }

    protected boolean isHitByLaser;
    
    public LaserShot isHit(Orientation orientation, LaserShot laser) {
        isHitByLaser = true;

        laser = isHitResult(orientation, laser);

        return laser;
    }
}
