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

    public Piece(boolean isMovable, boolean isRotatable) {
        this.isMovable = isMovable;
        this.isRotatable = isRotatable;
        this.notHitByLaserYet = true;
    }
    

    public abstract Laser isHitResult(Orientation orientationOfTheHitPiece, Laser laser);
    
    public Laser isHit(Orientation orientation, Laser laser) {

        markAsHit();
        
        laser = isHitResult(orientation, laser);
        
        return laser;
    }
    
    
    private void markAsHit(){
        this.setNotHitByLaserYet(true);
        
    }
    
    public boolean isMovable() {
        return isMovable;
    }

    public boolean isRotatable() {
        return isRotatable;
    }
    
    public void setNotHitByLaserYet(boolean notHitByLaserYet) {
        this.notHitByLaserYet = notHitByLaserYet;
    }
    
    
    


}
