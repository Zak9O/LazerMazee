package Main.Pieces;

import Main.Orientation;

import static Main.Orientation.Rotate90DegreesAntiClockWise;
import static Main.Orientation.Rotate90DegreesClockWise;

public class BeamSplitter extends ReflectivePiece {

    public BeamSplitter(boolean isMovable, boolean isRotatable) {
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
        if (pieceOrientation.isOppositeTo(laserOrientation) | pieceOrientation == laserOrientation)
            orientation = Rotate90DegreesAntiClockWise(laserOrientation);
        else {
            orientation = Rotate90DegreesClockWise(laserOrientation);
        }
        return orientation;
    }
}
