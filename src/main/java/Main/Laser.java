package Main;

import java.awt.*;

public class Laser {

    Point coordinates;

    Orientation orientation;

    boolean DidICrash;

    public void setDidICrash(boolean b) {
        this.DidICrash = b;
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
