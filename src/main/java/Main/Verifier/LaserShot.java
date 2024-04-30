package Main.Verifier;

import Main.Orientations.*;
import Main.Orientations.Orientation;
import Main.Pieces.Piece;
import Main.Point;

public class LaserShot {

  final int laserFragmentId;
  private Piece mostRecentlyHitPiece;
  private double x;
  private double y;
  private boolean isMoving;
  private Orientation orientation;

  public LaserShot(double x, double y, int laserFragmentId, Orientation orientation) {
    this.x = x;
    this.y = y;
    this.laserFragmentId = laserFragmentId;
    this.orientation = orientation;
    this.isMoving = true;
  }

  public LaserShot(Point coordinates, Orientation orientation, int laserFragmentId) {
    this(coordinates.x, coordinates.y, laserFragmentId, orientation);
  }

  public boolean isMoving() {
    return isMoving;
  }

  public void stop() {
    isMoving = false;
  }

  public Point getCoordinates() {
    return new Point(x, y);
  }

  public double getX() {
    return x;
  }

  public double getY() {
    return y;
  }

  public Orientation getOrientation() {
    return orientation;
  }

  public void setOrientation(Orientation orientation) {
    this.orientation = orientation;
  }

  public void moveLaserShot() {
    // Adding a small value to x and y to avoid rounding errors
    x = (x + Math.cos(Math.toRadians(orientation.degrees))) + 1E-15;
    y = (y + Math.sin(Math.toRadians(orientation.degrees))) + 1E-15;
  }

  public Piece getMostRecentlyHitPiece() {
    return mostRecentlyHitPiece;
  }

  public void setMostRecentlyHitPiece(Piece piece) {
    this.mostRecentlyHitPiece = piece;
  }
}
