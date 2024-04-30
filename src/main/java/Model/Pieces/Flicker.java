package Model.Pieces;

import Model.Orientations.Orientation;
import Model.Pieces.Types.Area;
import Model.Pieces.Types.NotATokenPiece;
import Model.Shapes.SegmentType;
import Model.Shapes.ShapeType;

public class Flicker extends Piece implements NotATokenPiece, Area {

  public Flicker(boolean isMovable, boolean isRotatable) {
    super(isMovable, isRotatable);
    shape = ShapeType.Circle;
  }

  @Override
  public Orientation[] hitByLaserStandard(
      Orientation pieceOrientation, Orientation laserOrientation) {
    return new Orientation[0];
  }

  public Orientation[] hitByLaserSandbox(
      SegmentType segmentType, Orientation sideOrientation, Orientation laserOrientation) {

    return new Orientation[] {new Orientation(laserOrientation.degrees + 1)};
  }
}
