package Main;

import java.awt.*;
import java.util.ArrayList;

public class LaserShot {

    private Point coordinates;
    private Orientation orientation;

    private boolean DidICrash;
    private final ArrayList<Point> laserTracker=new ArrayList<>();

    public ArrayList<Point> getLaserTracker() {
        return laserTracker;
    }

    public void setDidICrash(boolean b) {
        this.DidICrash = b;
    }

    public boolean getDidICrash(){
        return DidICrash;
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

    public void addPointToTracker(Point point) {
        laserTracker.add(point);
    }
}
