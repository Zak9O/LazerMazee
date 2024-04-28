package Main.Pieces;

import Main.GameMode;
import Main.Orientations.*;
import Main.Pieces.Types.NotATokenPiece;
import Main.Shapes.SegmentType;

import static Main.Shapes.ShapeType.CIRCLE;

public class CellBlocker extends  Piece implements NotATokenPiece {

    public CellBlocker(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
        shape = CIRCLE;

    }

    @Override
    public Orientation[] hitByLaserStandard(Orientation laserOrientation, Orientation sideOrPieceOrientation) {
        return new Orientation[]{laserOrientation};
    }

    @Override
    public Orientation[] hitByLaserSandbox(SegmentType segmentType, Orientation laserOrientation, Orientation sideOrPieceOrientation) {
        return new Orientation[]{laserOrientation};
    }

    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CellBlocker other = (CellBlocker) obj;
        return this.getIsMovable() == other.getIsMovable() &&
                this.getIsRotatable() == other.getIsRotatable();
    }
}
