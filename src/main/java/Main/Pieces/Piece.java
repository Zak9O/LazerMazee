package Main.Pieces;

public abstract class Piece {
    protected boolean isFixed;
    
    public Piece() {
        this.isFixed = false;
    }
    
    public Piece(boolean isFixed) {
        this.isFixed = isFixed;
    }

    public boolean isFixed() {
        return isFixed;
    }
}
