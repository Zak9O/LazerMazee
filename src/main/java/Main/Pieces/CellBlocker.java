package Main.Pieces;

import Main.Orientations.Orientation;
import Main.Pieces.Types.NotATokenPiece;
import Main.Shapes.SegmentType;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import static Main.Shapes.ShapeType.CIRCLE;

public class CellBlocker extends  Piece implements NotATokenPiece {

    @JsonCreator
    public CellBlocker(@JsonProperty("isMovable") boolean isMovable, @JsonProperty("isRotatable") boolean isRotatable) {
        super(isMovable, isRotatable);
        shape = CIRCLE;

    }

    @Override
    public Orientation[] hitByLaserStandard(Orientation pieceOrientation, Orientation laserOrientation) {
        return new Orientation[]{laserOrientation};
    }

    @Override
    public Orientation[] hitByLaserSandbox(SegmentType segmentType,  Orientation sideOrientation, Orientation laserOrientation) {
        return new Orientation[]{laserOrientation};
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
        CellBlocker other = (CellBlocker) obj;
        return this.getIsMovable() == other.getIsMovable() &&
                this.getIsRotatable() == other.getIsRotatable();
    }
}
