package Main.Pieces;

public abstract class NotATokenPiece extends Piece {
    public NotATokenPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    public NotATokenPiece() {
        super();
    }

    @Override
    public boolean isHitByLaser() {
        return true;
    }
}
