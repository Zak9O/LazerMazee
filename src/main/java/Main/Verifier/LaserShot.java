package Main.Verifier;

import Main.Orientations.Orientation;
import Main.Point;

 class LaserShot {
    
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

        //TODO ADD GAME MODE TYPE
        x = Math.round(x +  Math.cos(Math.toRadians(orientation.degrees)));
        y = Math.round(y +  Math.sin(Math.toRadians(orientation.degrees)));
    }
}
