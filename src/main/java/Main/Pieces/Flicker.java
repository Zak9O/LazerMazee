package Main.Pieces;

import Main.GameMode;
import Main.Orientations.Orientation;
import Main.Pieces.Types.Area;
import Main.Pieces.Types.NotATokenPiece;
import Main.Shapes.SegmentType;
import Main.Shapes.ShapeType;

import static Main.GameMode.SandboxMode;

public class Flicker extends Piece implements NotATokenPiece,Area {


    public Flicker(boolean isMovable, boolean isRotatable) {
        super(isMovable, isRotatable);
        shape = ShapeType.CIRCLE;
    }

    @Override
    public Orientation[] hitByLaserStandard(Orientation laserOrientation, Orientation sideOrPieceOrientation) {
        return new Orientation[0];
    }

    public Orientation[] hitByLaserSandbox(SegmentType segmentType, Orientation laserOrientation, Orientation sideOrientation) {

        return new Orientation[] {new Orientation(laserOrientation.degrees+10)};
    }

}