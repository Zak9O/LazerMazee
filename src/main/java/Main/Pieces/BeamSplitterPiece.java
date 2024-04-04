package Main.Pieces;

import Main.Laser;
import Main.Orientation;

public class BeamSplitterPiece extends Piece {
    public BeamSplitterPiece() {
    }

    public BeamSplitterPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Laser isHit(Orientation OrientationOfTheHitPiece, Laser laser) {
        return null;
    }
}
