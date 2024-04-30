package Model.Shapes;

import Model.Orientations.*;
import Model.Boards.Point;

public abstract class Shape {

  public Point center;

  public abstract void rotateShape(Orientation orientation);

  public abstract boolean isPointInsideShape(Point point);
}
