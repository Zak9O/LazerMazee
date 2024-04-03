package Main;

import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;

import java.awt.*;

public class Laser {

    Point coordinates;

    Orientation orientation;

    boolean DidICrash;

    boolean DidIHitTarget;

    //maybe new flag to count amount of targets

    public void setDidICrash() {
        this.DidICrash = true;
    }

    public void setDidIHitTarget() {
        this.DidIHitTarget = true;
    }

    public Orientation getOrientation() {
        return orientation;
    }
    public void setOrientation(Orientation orientation) {
        this.orientation = orientation;
    }

    public Point getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(Point coordinates) {
        this.coordinates = coordinates;
    }
}
