package Main;

import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;

import java.awt.*;

public class Laser {

    public boolean isSolutionCorrect(Board configuration, Piece piece) {

        Orientation orientation = configuration.getOrientationOf(piece);
        Point coordinates = configuration.positionOfPiece(piece);

        int size = configuration.getLengthOfBoard();

        if (HitWall(coordinates, size)) {
            return false;
        }

        return true;
    }


    private boolean HitWall(Point coordinates, int size) {
        return (coordinates.x >= size || coordinates.x < 0 || coordinates.y >= size || coordinates.y < 0 );
    }
}
