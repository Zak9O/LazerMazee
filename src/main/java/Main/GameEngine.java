package Main;

import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;

import java.awt.*;
import java.util.List;

public class GameEngine {
    
    private Level level;
    private Board board;
    private List<Piece> inventory;

    public Board getBoard() {
        return board;
    }

    public List<Piece> getInventory() {
        return inventory;
    }

    public void setInventory(List<Piece> inventory) {
        this.inventory = inventory;
    }
    
    public void placePiece(Piece piece, int x, int y) {
        inventory.remove(piece);
        board.placePiece(piece, x, y);
    }

    private int moveXAxis(int currentX, Orientation orientation ) {
        return currentX + (int) Math.cos(Math.toRadians(orientation.getDegrees()));
    }

    private int moveYAxis(int currentY, Orientation orientation ) {
        return currentY + (int) Math.sin(Math.toRadians(orientation.getDegrees()));
    }

    public boolean isSolutionCorrect(Board configuration, Laser initlaser) {
        LaserPiece laserPiece = configuration.tryFindLaserPiece();
        Orientation orientation = configuration.getOrientationOf(laserPiece);
        Point coordinates = configuration.positionOfPiece(laserPiece);
        int size = configuration.getLengthOfBoard();

        Laser laser;

        //makes sure that laser is assigned so java doesn't complain :)
        if (initlaser != null) {
            laser = initlaser;
        }

        else  {
            laser = new Laser();
            laser.setOrientation(orientation);
            laser.setCoordinates(new Point(
                    moveXAxis(coordinates.x , orientation),
                    moveYAxis(coordinates.y, orientation)));
        }

        if (DoesLaserHitWall(coordinates, size)) {
            return false;
        }

        Piece piece = configuration.getPiece(laser.getCoordinates().x, laser.getCoordinates().y);

        if (piece != null) {
            laser = piece.isHit(configuration.getOrientationOf(piece),laser);

            if (laser.DidICrash) {
                return false;

            } else if (laser.DidIHitTarget) {
                return true;

            } else {
                laser.setCoordinates(new Point(
                        moveXAxis(coordinates.x, orientation),
                        moveYAxis(coordinates.y, orientation)));
            }
        }

        else {
            laser.setCoordinates(new Point(
                    moveXAxis(coordinates.x, orientation),
                    moveYAxis(coordinates.y, orientation)));
        }


        isSolutionCorrect(configuration,laser);

        return false;
    }


    private boolean DoesLaserHitWall(Point coordinates, int size) {
        return (coordinates.x >= size || coordinates.x < 0 || coordinates.y >= size || coordinates.y < 0 );
    }


    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }
}
