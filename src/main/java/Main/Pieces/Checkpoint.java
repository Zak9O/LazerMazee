package Main.Pieces;

import Main.Orientations.*;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Checkpoint extends Piece {

    @JsonCreator
    public Checkpoint(@JsonProperty("isMovable") boolean isMovable, @JsonProperty("isRotatable") boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Orientation[] hitByLaser(Orientation pieceOrientation, Orientation laserOrientation) {
        boolean isAligned = pieceOrientation.isOppositeTo(laserOrientation) | pieceOrientation.equals(laserOrientation);

        if (!isAligned) return null;

        return new Orientation[]{laserOrientation};
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Checkpoint other = (Checkpoint) obj;
        return this.getIsMovable() == other.getIsMovable() &&
                this.getIsRotatable() == other.getIsRotatable();
    }
}
