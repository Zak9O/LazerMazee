package Main.Pieces;

import Main.Orientations.Orientation;
import Main.Point;
import Main.Shapes.*;

import static Main.Shapes.ShapeType.CIRCLE;

public class PieceBuilder {
    public PieceBuilder(){}

    public Shape createHitbox(Point coordinate, ShapeType shape, SegmentType[] sideTypes, Orientation orientation) {
        Shape hitbox;

        if (shape == CIRCLE) hitbox = new Circle(coordinate);
        else {
            SegmentedShape segmentedShape = new SegmentedShape(shape,coordinate);
            for (int i = 0; i < sideTypes.length ; i++) {
                segmentedShape.getSegments()[i].setType(sideTypes[i]);
            }
             hitbox = segmentedShape;
        }
        hitbox.rotateShape(orientation);
        return hitbox;
    }

    public Circle createSitbox(Point coordinate){
        return new Circle(coordinate);
    }
}
