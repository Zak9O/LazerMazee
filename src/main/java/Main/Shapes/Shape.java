package Main.Shapes;

import Main.Orientations.*;
import Main.Point;

public abstract class Shape {

    public Point center;

    public abstract void rotateShape(Orientation orientation);

    public Point getCenter() {
        return center;
    }

    public abstract boolean isPointInsideShape(Point point);
}
