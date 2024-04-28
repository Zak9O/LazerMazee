package Main.Pieces;

import Main.Orientation;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CellBlocker extends NotATokenPiece {
    @JsonCreator
    public CellBlocker(@JsonProperty("isMovable") boolean isMovable, @JsonProperty("isRotatable") boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Orientation[] hitByLaser(Orientation pieceOrientation, Orientation laserOrientation) {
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
