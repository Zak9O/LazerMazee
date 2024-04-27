package Main.Pieces;

import Main.Orientations.*;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;



import static Main.Orientations.Orientation.Rotate90DegreesAntiClockWise;
import static Main.Orientations.Orientation.Rotate90DegreesClockWise;

public class DoubleMirror extends ReflectivePiece {
    @JsonCreator
    public DoubleMirror(@JsonProperty("isMovable") boolean isMovable, @JsonProperty("isRotatable") boolean isRotatable) {
        super(isMovable, isRotatable);
    }

    @Override
    public Orientation[] hitByLaser(Orientation pieceOrientation, Orientation laserOrientation) {
        return new Orientation[]{Reflect(pieceOrientation, laserOrientation)};
    }

    @Override
    protected Orientation Reflect(Orientation pieceOrientation, Orientation laserOrientation) {
        boolean shouldReflectAntiClockwise = pieceOrientation.isOppositeTo(laserOrientation) | pieceOrientation.equals(laserOrientation);

        Orientation reflectedOrientation;

        if (shouldReflectAntiClockwise)
            reflectedOrientation = Rotate90DegreesAntiClockWise(laserOrientation);
        else
            reflectedOrientation = Rotate90DegreesClockWise(laserOrientation);

        return reflectedOrientation;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        DoubleMirror other = (DoubleMirror) obj;
        return this.getIsMovable() == other.getIsMovable() &&
                this.getIsRotatable() == other.getIsRotatable();
    }

}
