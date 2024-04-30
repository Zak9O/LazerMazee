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

        x = (x + Math.cos(Math.toRadians(orientation.degrees))) + 1E-15;
        y = (y + Math.sin(Math.toRadians(orientation.degrees))) + 1E-15;

        //TODO adding value will be wrong at some point.
        // u can fine tune it to one level, but if u flip that whole level, it wont work again.
        // because the errors will impact differently
        // note: full horisontal laser into full vertical
        // then flip that level, and constant will be fårkd
//        double deltaX = Math.cos(Math.toRadians(orientation.degrees));
//        double deltaY = Math.sin(Math.toRadians(orientation.degrees));
//        if (deltaX < getSettings().TOLERENCE) deltaX = 0;
//        if (deltaY < getSettings().TOLERENCE) deltaY = 0;
//        x = x + deltaX;
//        y = y + deltaY;
    }

    public Piece getMostRecentlyHitPiece() {
        return mostRecentlyHitPiece;
    }

    public void setMostRecentlyHitPiece(Piece piece) {
        this.mostRecentlyHitPiece = piece;
    }
}
