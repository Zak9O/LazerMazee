package Main.Pieces;

import Main.GameMode;
import Main.Orientations.Orientation;
import Main.Pieces.Types.NotATokenPiece;
import Main.Shapes.SegmentType;
import Main.Shapes.ShapeType;

import static Main.GameMode.SandboxMode;
import static Main.Shapes.SegmentType.*;

public class WallPiece extends Piece implements NotATokenPiece {

    public WallPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
        shape = ShapeType.SQUARE;
        sideTypes = new SegmentType[] {};
    }

    public Orientation[] hitByLaserStandard(Orientation pieceOrientation, Orientation laserOrientation) {
        return new Orientation[0];
    }
    public Orientation[] hitByLaserSandbox(SegmentType segmentType, Orientation laserOrientation, Orientation sideOrientation) {
        return new Orientation[0];
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        WallPiece other = (WallPiece) obj;
        return this.getIsMovable() == other.getIsMovable() &&
                this.getIsRotatable() == other.getIsRotatable();
    }
}
