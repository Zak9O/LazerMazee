package Main.Pieces;

import Main.Orientation;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Checkpoint extends Piece {

    @JsonCreator
    public Checkpoint(@JsonProperty("isMovable") boolean isMovable, @JsonProperty("isRotatable") boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Orientation[] hitByLaser(Orientation pieceOrientation, Orientation laserOrientation) {
        boolean isAligned = pieceOrientation.isOppositeTo(laserOrientation) | pieceOrientation == laserOrientation;

        if (!isAligned) return null;

        return new Orientation[]{laserOrientation};
    }
}
