package Main.Verifier;

import Main.Orientations.Orientation;
import Main.Point;
import Main.Orientations.*;

import Main.Pieces.Piece;
import Main.Point;

 public class LaserShot {
    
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

    private Piece mostRecentlyHitPiece;
    private double x;
    private double y;
    private boolean isMoving;

     public boolean isMoving() {
         return isMoving;
     }

     public void stop() {
         isMoving = false;
     }

     final int laserFragmentId;
    
    public Point getCoordinates() {
        return new Point(x, y);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    private Orientation orientation;

    public Orientation getOrientation() {
        return orientation;
    }

    public void setOrientation(Orientation orientation) {
        this.orientation = orientation;
    }

    public void moveLaserShot() {
        x = x +  Math.cos(Math.toRadians(orientation.degrees));
        y = y +  Math.sin(Math.toRadians(orientation.degrees));
    }

     public Piece getMostRecentlyHitPiece() {
        return mostRecentlyHitPiece;
     }

     public void setMostRecentlyHitPiece(Piece piece) {
        this.mostRecentlyHitPiece = piece;
     }
 }
