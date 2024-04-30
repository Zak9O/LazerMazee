package Model.Pieces;

import Model.Orientations.Orientation;
import Model.Pieces.Types.NotATokenPiece;
import Model.Shapes.SegmentType;
import Model.Shapes.ShapeType;

public class WallPiece extends Piece implements NotATokenPiece {

  public WallPiece(boolean isMovable, boolean isRotatable) {
    super(isMovable, isRotatable);
    shape = ShapeType.Square;
    sideTypes = new SegmentType[] {};
  }

  public Orientation[] hitByLaserStandard(
      Orientation pieceOrientation, Orientation laserOrientation) {
    return new Orientation[0];
  }

  public Orientation[] hitByLaserSandbox(
      SegmentType segmentType, Orientation sideOrientation, Orientation laserOrientation) {
    return new Orientation[0];
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    WallPiece other = (WallPiece) obj;
    return this.getIsMovable() == other.getIsMovable()
        && this.getIsRotatable() == other.getIsRotatable();
  }
}
