package Main.Verifier;

import Main.Boards.Board;
import Main.Boards.SandboxBoard;
import Main.GameModes;
import Main.Orientations.Orientation;
import Main.Point;
import Main.Orientations.*;

import Main.Pieces.Piece;
import Main.Point;
import Main.Settings;

import java.lang.module.Configuration;

import static Main.Settings.getSettings;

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
