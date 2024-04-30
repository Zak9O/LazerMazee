package Model.Pieces;

import static Model.Shapes.SegmentType.Crash;

import Model.Orientations.Orientation;
import Model.Pieces.Types.NotATokenPiece;
import Model.Shapes.SegmentType;
import Model.Shapes.ShapeType;

public class LaserPiece extends Piece implements NotATokenPiece {

  public LaserPiece(boolean isMovable, boolean isRotatable) {
    super(isMovable, isRotatable);
    shape = ShapeType.Square;
    sideTypes = new SegmentType[] {Crash, Crash, Crash, Crash};
  }

  public LaserPiece() {
    super();
  }

  public Orientation[] hitByLaserStandard(
      Orientation pieceOrientation, Orientation laserOrientation) {
    return null;
  }

  public Orientation[] hitByLaserSandbox(
      SegmentType segmentType, Orientation sideOrientation, Orientation laserOrientation) {
    return null;
  }

  @Override
  public int hashCode() {
    int result = 7;
    int c1, c2;
    c1 = this.isMovable ? 0 : 1;
    c2 = this.isRotatable ? 0 : 1;
    result = 37 * result * (c1 + c2);
    return result;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    LaserPiece other = (LaserPiece) obj;
    return this.getIsMovable() == other.getIsMovable()
        && this.getIsRotatable() == other.getIsRotatable();
  }
}
