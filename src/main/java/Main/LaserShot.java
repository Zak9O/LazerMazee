package Main;

import java.awt.*;

public class LaserShot {
    public LaserShot(Point coordinates, Orientation orientation) {
        this.coordinates = coordinates;
        this.orientation = orientation;
        hasCrashed = false;
    }

    private Point coordinates;
    
    private Orientation orientation;

    private boolean hasCrashed;

    public void setHasCrashed(boolean b) {
        this.hasCrashed = b;
    }

    public boolean getHasCrashed(){
        return hasCrashed;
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
    
    public void moveToNextPosition() {
        coordinates.x = coordinates.x + (int) Math.cos(Math.toRadians(orientation.degrees));
        coordinates.y = coordinates.y + (int) Math.sin(Math.toRadians(orientation.degrees));
    }
}
