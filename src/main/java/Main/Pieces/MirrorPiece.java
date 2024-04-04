package Main.Pieces;

import Main.Laser;
import Main.Orientation;

public class MirrorPiece extends ReflectivePiece {

    public MirrorPiece() {
        super();
    }

    public MirrorPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Laser isHit(Orientation OrientationOfTheHitPiece, Laser laser) {
        return null;
    }

    @Override
    public Laser Reflect(Orientation orientationOfTheHitPiece, Laser laser) {
        return null;
    }
}
