package Main.Pieces;

import Main.Laser;
import Main.Orientation;

public class DoubleMirrorPiece extends Piece {
    public DoubleMirrorPiece() {
    }

    public DoubleMirrorPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Laser isHit(Orientation OrientationOfTheHitPiece, Laser laser) {
        return null;
    }
}
