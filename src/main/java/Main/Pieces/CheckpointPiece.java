package Main.Pieces;

import Main.Laser;
import Main.Orientation;

public class CheckpointPiece extends Piece {
    public CheckpointPiece() {
    }

    public CheckpointPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Laser isHit(Orientation OrientationOfTheHitPiece, Laser laser) {
        return null;
    }
}
