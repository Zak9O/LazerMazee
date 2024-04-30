package Main.Shapes;

import Main.Orientations.*;
import Main.Point;

import java.util.ArrayList;
import java.util.List;

import static Main.Settings.*;
import static Main.Shapes.LineSegments.findCornerCoordinatesOfSegment;


public class SegmentedShape extends Shape {

    @Override
    public void rotateShape(Orientation orientation) {
        for(LineSegments lineSegment:segments) {
            lineSegment.rotateSegmentAroundPoint(orientation, center);
        }
    }

    LineSegments[] segments;



    public SegmentedShape(ShapeType type, Point center) {

        this.center=center;

        switch (type) {
            case TRIANGLE -> createTriangle(center);
            case SQUARE -> createSquare(center);
            case RECTANGLE -> createRectangle(center);
        };

    }

    private void createTriangle(Point center) {
        Point[] cornerPoints =  findCornerCoordinatesOfSegment(center, new Orientation(getSettings().DEFAULT_ORIENTATION_HITBOX));
        Point A = cornerPoints[0];
        Point C = cornerPoints[1];
        Point B = new Point(cornerPoints[0].x,cornerPoints[1].y);
        segments = createSegmentedShapeFromPoints(A,B,C);
    }

    private void createSquare(Point center) {
        Point[] cornerPoints =  findCornerCoordinatesOfSegment(center, new Orientation(getSettings().DEFAULT_ORIENTATION_HITBOX));
        Point A = cornerPoints[0];
        Point C = cornerPoints[1];
        Point B = new Point(cornerPoints[0].x,cornerPoints[1].y);
        Point D = new Point(cornerPoints[1].x,cornerPoints[0].y);
        segments = createSegmentedShapeFromPoints(A,B,C,D);
    }

    private void createRectangle(Point center) {
        Point[] cornerPoints =  findCornerCoordinatesOfSegment(center, new Orientation(getSettings().DEFAULT_ORIENTATION_HITBOX + getSettings().DEFAULT_ORIENTATION_RECTANGULAR_HITBOX));
        Point B = cornerPoints[1];
        Point D = cornerPoints[0];
        Point A = new Point(cornerPoints[1].x,cornerPoints[0].y);
        Point C = new Point(cornerPoints[0].x,cornerPoints[1].y);
        segments = createSegmentedShapeFromPoints(A,B,C,D);
        rotateShape(new Orientation(45 + 90));

    }

    public boolean isPointInsideShape(Point point) {
        int intersections = 0;

        // Iterate through each line segment of the shape
        for (LineSegments segment : segments) {

            if (segment.isPointOnSegment(point)) {
                return false;
            }

            if (segment.isPointOnYAxis(point)) {

                double intersectionX = segment.calculateIntersectionX(point);

                // Check if the intersection point is exactly the same as the test point
                if (Math.abs(intersectionX - point.x) < getSettings().TOLERENCE) {
                    return false;
                }

                if (point.x < intersectionX) {
                    intersections++;
                }
            }
        }

        // If the number of intersections is odd, the point is inside the shape
        return intersections % 2 == 1;
    }
    public LineSegments getClosestSegmentFromPoint(Point point) {
        LineSegments closestSegment = null;

        //getting largest possible distance
        double closestDistance = Double.MAX_VALUE;

        for (LineSegments segment : segments) {
            Point startPoint = segment.getstartPoint();
            Point endPoint = segment.getendPoint();


            double distance = distanceToSegment(point, startPoint, endPoint);

            //if the distance was smaller than
            if (distance < closestDistance) {
                closestDistance = distance;
                closestSegment = segment;
            }
        }

        return closestSegment;
    }
    private double distanceToSegment(Point p, Point start, Point end) {
        double xDelta = end.x - start.x;
        double yDelta = end.y - start.y;

        if ((xDelta == 0) && (yDelta == 0)) {
            // This is a point, not a line segment.
            return Math.sqrt(Math.pow(p.x - start.x, 2) + Math.pow(p.y - start.y, 2));
        }

        double u = ((p.x - start.x) * xDelta + (p.y - start.y) * yDelta) / (xDelta * xDelta + yDelta * yDelta);

        // Calculate the closest point on the segment
        double closestX, closestY;
        if (u < 0) {
            closestX = start.x;
            closestY = start.y;
        } else if (u > 1) {
            closestX = end.x;
            closestY = end.y;
        } else {
            closestX = start.x + u * xDelta;
            closestY = start.y + u * yDelta;
        }

        // Calculate the distance from the point to the closest point on the segment
        return Math.sqrt(Math.pow(p.x - closestX, 2) + Math.pow(p.y - closestY, 2));
    }
    private LineSegments[] createSegmentedShapeFromPoints(Point... points) {

        LineSegments[] segments = new LineSegments[points.length];

        for (int i = 0; i < points.length; i++) {


            Point startPoint = points[i];
            Point endPoint = points[(i + 1) % points.length]; // Wrap around for the last point
            segments[i] = new LineSegments(startPoint, endPoint);
        }

        return segments;
    }

    public LineSegments[] getSegments() {
        return segments;
    }




}




