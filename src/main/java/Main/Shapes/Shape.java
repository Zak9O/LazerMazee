package Main.Shapes;

import Main.Orientations.*;
import Main.Point;

public abstract class Shape {

    public Point center;

    public abstract void rotateShape(Orientation orientation);
    public abstract boolean isPointInsideShape(Point point);

    public Point getCenter() {
        return center;
    }


}
