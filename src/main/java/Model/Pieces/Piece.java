package Model.Pieces;

import static Model.GameEngine.GameModes.SandboxMode;

import Model.GameEngine.GameModes;
import Model.Orientations.*;
import Model.Pieces.Types.NotATokenPiece;
import Model.Pieces.Types.ReflectivePiece;
import Model.Shapes.*;
import com.fasterxml.jackson.annotation.*;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME)
@JsonSubTypes({
  @JsonSubTypes.Type(value = NotATokenPiece.class, name = "NotATokenPiece"),
  @JsonSubTypes.Type(value = ReflectivePiece.class, name = "ReflectivePiece"),
  @JsonSubTypes.Type(value = LaserPiece.class, name = "LaserPiece"),
  @JsonSubTypes.Type(value = Checkpoint.class, name = "Checkpoint")
})
public abstract class Piece {

  public ShapeType shape;

  @JsonProperty("isMovable")
  protected boolean isMovable;

  @JsonProperty("isRotatable")
  protected boolean isRotatable;

  protected SegmentType[] sideTypes;

  public Piece() {
    this(true, true);
  }

  @JsonCreator
  public Piece(
      @JsonProperty("isMovable") boolean isMovable,
      @JsonProperty("isRotatable") boolean isRotatable) {
    this.isMovable = isMovable;
    this.isRotatable = isRotatable;
  }

  public ShapeType getShape() {
    return shape;
  }

  public SegmentType[] getSideTypes() {
    return sideTypes;
  }

  public Orientation[] hitByLaser(
      GameModes mode, Orientation sideOrPieceOrientation, Orientation laserOrientation) {
    return hitByLaser(mode, null, laserOrientation, sideOrPieceOrientation);
  }

  public Orientation[] hitByLaser(
      GameModes mode,
      SegmentType segmentType,
      Orientation laserOrientation,
      Orientation sideOrPieceOrientation) {
    if (mode == SandboxMode) {
      return hitByLaserSandbox(segmentType, laserOrientation, sideOrPieceOrientation);
    }
    return hitByLaserStandard(sideOrPieceOrientation, laserOrientation);
  }

  public abstract Orientation[] hitByLaserStandard(
      Orientation pieceOrientation, Orientation laserOrientation);

  public abstract Orientation[] hitByLaserSandbox(
      SegmentType segmentType, Orientation sideOrientation, Orientation laserOrientation);

  public boolean getIsMovable() {
    return isMovable;
  }

  public boolean getIsRotatable() {
    return isRotatable;
  }
}
