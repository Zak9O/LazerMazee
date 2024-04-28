package Main.Pieces;


import Main.Orientations.Orientation;

import Main.Pieces.*;
import Main.Point;
import Main.Shapes.Circle;
import Main.Shapes.LineSegment;
import Main.Shapes.SegmentedShape;
import Main.Shapes.Shape;

import java.util.List;

import static Main.Shapes.SegmentType.*;
import static Main.Shapes.SegmentedShapeType.*;

public class PieceHitbox {

    private Shape shape;

    public PieceHitbox(Piece piece, Point center, Orientation orientation) {
        //TODO: Why not move this functionality to the Piece class?
        
        //Hitbox Circle:
        if (piece instanceof Flicker) createHitBoxFlicker(center);
        if (piece instanceof CellBlocker) createHitBoxFlicker(center);

        //Hitbox Rectangle:
        if (piece instanceof DoubleMirror) createHitBoxDoubleMirror(center, orientation);
        if (piece instanceof BeamSplitter) createHitBoxDoubleMirror(center, orientation);
        if (piece instanceof Checkpoint) createHitBoxCheckPoint(center, orientation);

        //Hitbox Squares
        if (piece instanceof LaserPiece) createHitBoxLaserPiece(center, orientation);
        if (piece instanceof WallPiece) createHitBoxLaserPiece(center, orientation);

        //Triangle
        if (piece instanceof TargetAndMirror) createHitBoxTargetAndMirror(center, orientation);
    }

    private void createHitBoxCheckPoint(Point center, Orientation orientation) {
        SegmentedShape rectangle = new SegmentedShape(RECTANGLE, center);

        //its spawns as UP or DOWN rotated 45 degrees. So we rotate 45 degrees to get it to be right or left.
        rectangle.rotateShape(new Orientation(45));

        List<LineSegment> segments = rectangle.getSegments();
        segments.get(0).setType(AIR);
        segments.get(1).setType(CRASH);
        segments.get(2).setType(AIR);
        segments.get(3).setType(CRASH);

        this.shape = rectangle;
    }

    private void createHitBoxDoubleMirror(Point center, Orientation orientation) {
        SegmentedShape rectangle = new SegmentedShape(RECTANGLE, center);

        //its spawns as up or down, but should spawn as right
        rectangle.rotateShape(new Orientation(90).addOrientations(orientation));

        List<LineSegment> segments = rectangle.getSegments();
        segments.get(0).setType(REFLEXIVE);
        segments.get(1).setType(CRASH);
        segments.get(2).setType(REFLEXIVE);
        segments.get(3).setType(CRASH);

        this.shape = rectangle;
    }

    private void createHitBoxFlicker(Point center) {
        this.shape = new Circle(center);
    }

    private void createHitBoxLaserPiece(Point center, Orientation orientation) {
        SegmentedShape square = new SegmentedShape(SQUARE, center);

        List<LineSegment> segments = square.getSegments();
        segments.get(0).setType(CRASH);
        segments.get(1).setType(CRASH);
        segments.get(2).setType(CRASH);
        segments.get(3).setType(CRASH);

        this.shape = square;
    }

    private void createHitBoxTargetAndMirror(Point center, Orientation orientation) {
        SegmentedShape triangle = new SegmentedShape(TRIANGLE, center);
        triangle.rotateShape(orientation);

        List<LineSegment> segments = triangle.getSegments();
        segments.get(0).setType(TARGET);
        segments.get(1).setType(CRASH);
        segments.get(2).setType(REFLEXIVE);

        this.shape = triangle;
    }

    public void rotateHitbox(Orientation orientation) {
        shape.rotateShape(orientation);
    }

    public Shape getShape() {
        return shape;
    }
}
