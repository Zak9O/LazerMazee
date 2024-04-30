package Main.Pieces;

import static Main.Shapes.SegmentType.CRASH;

import Main.Orientations.Orientation;
import Main.Pieces.Types.NotATokenPiece;
import Main.Shapes.SegmentType;
import Main.Shapes.ShapeType;

public class LaserPiece extends Piece implements NotATokenPiece {

    public LaserPiece(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
        shape = ShapeType.SQUARE;
        sideTypes = new SegmentType[] {CRASH,CRASH,CRASH,CRASH};
    }
    public LaserPiece() {
        super();
    }


    public Orientation[] hitByLaserStandard(Orientation pieceOrientation, Orientation laserOrientation) {
        return null;
    }

    public Orientation[] hitByLaserSandbox(SegmentType segmentType,  Orientation sideOrientation, Orientation laserOrientation) {
        return null;
    }

    @Override
    public int hashCode() {
        int result = 7;
        int c1,c2;
        c1 = this.isMovable ? 0 : 1;
        c2 = this.isRotatable ? 0 : 1;
        result = 37*result* (c1+c2);
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LaserPiece other = (LaserPiece) obj;
        return this.getIsMovable() == other.getIsMovable() && this.getIsRotatable() == other.getIsRotatable();
    }
}
