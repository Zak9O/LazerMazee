package Main;

import java.awt.*;

public class LaserShot {

    private Point coordinates;
    
    private Orientation orientation;

    private boolean DidICrash;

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
    
    public void moveToNextPosition() {
        coordinates.x = coordinates.x + (int) Math.cos(Math.toRadians(orientation.degrees));
        coordinates.y = coordinates.y + (int) Math.sin(Math.toRadians(orientation.degrees));
    }
}
