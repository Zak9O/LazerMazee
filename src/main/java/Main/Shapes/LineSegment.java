package Main.Shapes;

import Main.Orientations.*;
import Main.Point;
import static Main.Settings.*;


public class LineSegment extends Shape {

    Point startPoint;
    Point endPoint;
    SegmentType type;
    Orientation orientation;

    public LineSegment(Point startPoint, Point endPoint){
        this.startPoint=startPoint;
        this.endPoint=endPoint;
        this.center = findCenter(startPoint, endPoint);
        this.orientation = new Orientation(calculateOrientation(startPoint,endPoint));
    }

    public LineSegment(Point center) {
        this.center = center;

        double r = getSettings().SITBOX_RADIUS;
        Orientation orientation = new Orientation(getSettings().DEFAULT_ORIENTATION_HITBOX);

        Point[] corners = findCornerCoordinatesOfSegment(center, orientation);

        this.startPoint = corners[0];
        this.endPoint = corners[1];
        this.orientation = new Orientation(calculateOrientation(startPoint,endPoint));

    }



    private Point findCenter(Point startPoint, Point endPoint) {

        double centerX = (startPoint.x + endPoint.x) / 2;
        double centerY = (startPoint.y + endPoint.y) / 2;

        return new Point(centerX,centerY);

    }

    public static Point[] findCornerCoordinatesOfSegment(Point center, Orientation orientation) {

        double r = getSettings().getSettings().SITBOX_RADIUS;

        double x =  (center.x + r * Math.cos(Math.toRadians(orientation.degrees)));
        double y =  (center.y + r * Math.sin(Math.toRadians(orientation.degrees)));
        Point upper = new Point(x,y);

        double x1 =  (center.x + r * Math.cos(Math.toRadians(orientation.degrees-180)));
        double y1 =  (center.y + r * Math.sin(Math.toRadians(orientation.degrees-180)));

        Point lower = new Point(x1,y1);

        return new Point[]{lower,upper};
    }

    private double calculateOrientation(Point startPoint, Point endPoint) {
        if (startPoint.x == endPoint.x) {
            if (endPoint.y > startPoint.y) {
                return 90; // Line is vertical and pointing upwards
            } else {
                return 270; // Line is vertical and pointing downwards
            }
        } else if (startPoint.y == endPoint.y) {
            if (endPoint.x > startPoint.x) {
                return 0; // Line is horizontal and pointing to the right
            } else {
                return 180; // Line is horizontal and pointing to the left
            }
        } else {
            // Calculate differences in coordinates
            double deltaY = endPoint.y - startPoint.y;
            double deltaX = endPoint.x - startPoint.x;

            // Calculate orientation using arctangent function
            double orientation = Math.toDegrees(Math.atan2(deltaY, deltaX));

            return orientation;
        }
    }


    public boolean isPointOnYAxis(Point point) {
        return (startPoint.y < point.y && endPoint.y >= point.y) ||
                (endPoint.y < point.y && startPoint.y >= point.y);
    }

    public  Point rotatePoint(Point center, Point point, Orientation orientation) {
        //Convert orientation from degrees to radians

        double angleRadians =  Math.toRadians(orientation.degrees);

        //Calculate the coordinates of the rotated point
        double rotatedX =  (center.x + (point.x - center.x) * Math.cos(angleRadians) - (point.y - center.y) * Math.sin(angleRadians));
        double rotatedY =  (center.y + (point.x - center.x) * Math.sin(angleRadians) + (point.y - center.y) * Math.cos(angleRadians));

        return new Point(rotatedX, rotatedY);
    }
    @Override
    public void rotateShape(Orientation orientation) {
        //dormant prob not good
    }

    public void rotateSegmentAroundPoint(Orientation orientation, Point point) {

        startPoint = rotatePoint(point,startPoint,orientation);
        endPoint = rotatePoint(point,endPoint,orientation);

        this.orientation = new Orientation(calculateOrientation(startPoint,endPoint));
    }



    //consider empty the isPointInsideShape dont konw if used
    @Override
    public boolean isPointInsideShape(Point point) {
        // Calculate vectors representing the segments
        double v1x = endPoint.x - startPoint.x;
        double v1y = endPoint.y - startPoint.y;
        double v2x = point.x - startPoint.x;
        double v2y = point.y - startPoint.y;

        // Calculate the cross product
        double crossProduct = v1x * v2y - v1y * v2x;

        // Check if the point is colinear with the line segment
        if (Math.abs(crossProduct) > getSettings().TOLERENCE) { // Using epsilon for numerical stability
            return false; // Point is not colinear with the line segment
        }

        // Check if the point is within the x and y bounds of the line segment
        double dotProduct = v1x * v2x + v1y * v2y;
        if (dotProduct < 0 || dotProduct > v1x * v1x + v1y * v1y) {
            return false; // Point is not within the x and y bounds of the line segment
        }

        return true; // Point is on the line segment
    }
    public double calculateIntersectionX(Point point) {
        return (point.y - startPoint.y) * (endPoint.x - startPoint.x) /
                (endPoint.y - startPoint.y) + startPoint.x;
    }




    public void setType(SegmentType type) {
        this.type = type;
    }

    public Orientation getOrientation() {
        return orientation;
    }

    public SegmentType getType() {
        return type;
    }

    public Point getstartPoint() {
        return startPoint;
    }
    public Point getendPoint() {
        return endPoint;
    }










}
