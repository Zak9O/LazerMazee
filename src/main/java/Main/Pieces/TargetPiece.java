package Main.Pieces;

public class TargetPiece extends Piece {
    
    private boolean MustBeHit;

    public TargetPiece() {
    }

    public TargetPiece(boolean isMovable, boolean isRotatable, boolean mustBeHit) {
        super(isMovable, isRotatable);
        MustBeHit = mustBeHit;
    }
}
