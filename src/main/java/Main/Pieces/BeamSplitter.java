package Main.Pieces;

import Main.Orientations.Orientation;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import static Main.Orientations.Orientation.Rotate90DegreesAntiClockWise;
import static Main.Orientations.Orientation.Rotate90DegreesClockWise;


public class BeamSplitter extends ReflectivePiece {
    @JsonCreator
    public BeamSplitter(@JsonProperty("isMovable") boolean isMovable, @JsonProperty("isRotatable") boolean isRotatable) {
        super(isMovable, isRotatable);
    }
    @Override
    public Orientation[] hitByLaser(Orientation pieceOrientation, Orientation laserOrientation) {

        Orientation reflectedOrientation = Reflect(pieceOrientation, laserOrientation);

        return new Orientation[]{laserOrientation, reflectedOrientation};
    }

    @Override
    protected Orientation Reflect(Orientation pieceOrientation, Orientation laserOrientation) {
        Orientation orientation;
        if (pieceOrientation.isOppositeTo(laserOrientation) | pieceOrientation.equals(laserOrientation))
            orientation = Rotate90DegreesAntiClockWise(laserOrientation);
        else {
            orientation = Rotate90DegreesClockWise(laserOrientation);
        }
        return orientation;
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
        BeamSplitter other = (BeamSplitter) obj;
        return this.getIsMovable() == other.getIsMovable() &&
                this.getIsRotatable() == other.getIsRotatable();
    }
}
