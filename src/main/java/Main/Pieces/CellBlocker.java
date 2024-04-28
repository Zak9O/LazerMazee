package Main.Pieces;

import Main.GameMode;
import Main.Orientations.*;
import Main.Shapes.SegmentType;

public class CellBlocker extends NotATokenPiece {

    public CellBlocker(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    public Orientation[] hitByLaser(GameMode mode, Orientation laserOrientation, Orientation sideOrPieceOrientation) {
        return hitByLaser(mode, null, laserOrientation,sideOrPieceOrientation);
    }
    public Orientation[] hitByLaser(GameMode mode, SegmentType segmentType, Orientation laserOrientation, Orientation sideOrPieceOrientation) {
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
