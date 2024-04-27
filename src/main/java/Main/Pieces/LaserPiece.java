package Main.Pieces;

import Main.GameMode;
import Main.Orientations.*;
import Main.Shapes.SegmentType;

import static Main.GameMode.SandboxMode;

public class LaserPiece extends NotATokenPiece {

    public LaserPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    public LaserPiece() {
        super();
    }


    public Orientation[] hitByLaser(GameMode mode, Orientation laserOrientation, Orientation sideOrPieceOrientation) {
        return hitByLaser(mode, null, laserOrientation,sideOrPieceOrientation);
    }
    public Orientation[] hitByLaser(GameMode mode, SegmentType segmentType, Orientation laserOrientation, Orientation sideOrPieceOrientation) {

        super.mode = mode;
        if (mode == SandboxMode) {

            return hitByLaserSandbox(segmentType, laserOrientation, sideOrPieceOrientation);
        }
        return hitByLaserStandard(sideOrPieceOrientation, laserOrientation);
    }

    public Orientation[] hitByLaserStandard(Orientation pieceOrientation, Orientation laserOrientation) {

        return null;
    }

    public Orientation[] hitByLaserSandbox(SegmentType segmentType, Orientation laserOrientation, Orientation sideOrientation) {

        return null;
    }



    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LaserPiece other = (LaserPiece) obj;
        return this.getIsMovable() == other.getIsMovable() &&
                this.getIsRotatable() == other.getIsRotatable();
    }
}
