package Model.Pieces;

import static Model.Orientations.Orientation.Rotate90DegreesAntiClockWise;
import static Model.Orientations.Orientation.Rotate90DegreesClockWise;
import static Model.Shapes.SegmentType.*;

import Model.Orientations.Orientation;
import Model.Pieces.Types.ReflectivePiece;
import Model.Shapes.SegmentType;
import Model.Shapes.ShapeType;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class DoubleMirror extends ReflectivePiece {
  @JsonCreator
  public DoubleMirror(
      @JsonProperty("isMovable") boolean isMovable,
      @JsonProperty("isRotatable") boolean isRotatable) {
    super(isMovable, isRotatable);

    shape = ShapeType.Rectangle;
    sideTypes = new SegmentType[] {Reflexive, Crash, Reflexive, Crash};
  }

  @Override
  public Orientation[] hitByLaserStandard(
      Orientation pieceOrientation, Orientation laserOrientation) {
    return new Orientation[] {reflectStandard(pieceOrientation, laserOrientation)};
  }

  @Override
  public Orientation[] hitByLaserSandbox(
      SegmentType segmentType, Orientation sideOrientation, Orientation laserOrientation) {

    if (segmentType == Reflexive) {
      return new Orientation[] {reflectSandbox(sideOrientation, laserOrientation)};
    }
    return new Orientation[] {};
  }

  @Override
  public Orientation reflectSandbox(Orientation sideOrientation, Orientation laserOrientation) {

    double outGoing =
        laserOrientation.degrees - 2 * (laserOrientation.degrees - sideOrientation.degrees);

    return new Orientation((outGoing + 360) % 360);
  }

  @Override
  public Orientation reflectStandard(Orientation pieceOrientation, Orientation laserOrientation) {

    Orientation orientation;
    boolean shouldAntiReflectClockwise =
        pieceOrientation.isOppositeTo(laserOrientation) | pieceOrientation.equals(laserOrientation);

    if (shouldAntiReflectClockwise) orientation = Rotate90DegreesAntiClockWise(laserOrientation);
    else {
      orientation = Rotate90DegreesClockWise(laserOrientation);
    }
    return orientation;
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
    DoubleMirror other = (DoubleMirror) obj;
    return this.getIsMovable() == other.getIsMovable()
        && this.getIsRotatable() == other.getIsRotatable();
  }
}
