package Main.Shapes;

import Main.Orientations.*;
import Main.Point;

import static Main.Settings.getSettings;


public class Circle extends Shape {

    public Circle(Point center) {
        super.center = center;
        this.radius = getSettings().SITBOX_RADIUS;
    }

    @Override
    public boolean isPointInsideShape(Point point) {
        double distance = Math.sqrt(Math.pow(center.x - point.x, 2) + Math.pow(center.y - point.y, 2));

        return distance <= radius;
    }

    @Override
    public void rotateShape(Orientation orientation) {
        //Does not make sence for circle :)
    }

    private final double radius;



    public Point findPointOnCircumference(Orientation orientation){
        double x =  (center.x + radius * Math.cos(Math.toRadians(orientation.degrees)));
        double y =  (center.y + radius * Math.sin(Math.toRadians(orientation.degrees)));
        return new Point(x,y);
    }

    public boolean intersectsOnMoreThanOnePoint(Circle other) {
        double distance =  center.distance(other.center);
        double sumOfRadii = radius + other.radius;
        return distance <= sumOfRadii;

    }

}
