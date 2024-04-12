package Main;

import Main.Level.Level;
import Main.Pieces.*;

import java.awt.*;
import java.util.List;

import static Main.LaserTracker.addLaserTrackers;

public class GameEngine {

    private Level level;
    private Board configuration;
    private List<Piece> inventory;

    private int targetsHit = 0;

    public LaserStatusCode isSolutionCorrect(LaserShot initlaser) {

        LaserStatusCode statusCode = shootLaser(initlaser);
        LaserStatusCode statusCode1 = wereAllTargetsAndTokensHit();

        targetsHit = 0;

        return LaserStatusCode.ReturnNonOkay(statusCode, statusCode1);
    }

    private LaserShot initializeLaserIfNull(LaserShot laser) {
        if (laser == null) {
            laser = initializeLaser();
        }
        return laser;
    }

    private LaserStatusCode shootLaser(LaserShot laser) {
        laser = initializeLaserIfNull(laser);
        if (laser == null) return LaserStatusCode.NotSpawned;

        boolean isOutOfBounds = configuration.isOutOfBounds(laser.getCoordinates());
        if (isOutOfBounds) return LaserStatusCode.OutOfBounds;

        Piece piece = configuration.getPiece(laser.getCoordinates());

        if (piece == null) {
            laser.moveToNextPosition();
            return shootLaser(laser);
        }

        //TODO: breaks because non token pieces can be hit
        //DONE??
        if (piece instanceof LaserPiece)
            return LaserStatusCode.LaserHitsCrashableSideOfPiece;

        Orientation pieceOrientation = configuration.getOrientationOf(piece);

        if (piece instanceof BeamSplitter) {

            LaserShot laser_second = ((Token) piece).isHit(pieceOrientation, laser);

            laser.moveToNextPosition();
            laser_second.moveToNextPosition();

            return LaserStatusCode.ReturnNonOkay(shootLaser(laser), shootLaser(laser_second));
        }

        laser = ((Token) piece).isHit(pieceOrientation, laser);

        if (laser.getDidICrash()) {
            return LaserStatusCode.LaserHitsCrashableSideOfPiece;
        }

        if (piece instanceof TargetAndMirror && ((TargetAndMirror) piece).AmIATarget && ((TargetAndMirror) piece).WasMyTargetHitByLaser) {
            this.targetsHit += 1;
            return LaserStatusCode.TargetHit;
        }

        laser.moveToNextPosition();
        return shootLaser(laser);
    }

    private LaserStatusCode wereAllTargetsAndTokensHit() {
        int TargetsToBeHit = 0;

        List<Piece> pieces = configuration.getPiecesOnBoard();

        for (Piece piece : pieces) {
            if (piece instanceof TargetAndMirror) {
                TargetsToBeHit += 1;
            }
            if (piece instanceof Token) {
                if (!((Token) piece).isHitByLaser()) return LaserStatusCode.NotAllTokensWasHit;
            }
        }

        if (TargetsToBeHit != this.targetsHit) return LaserStatusCode.NotAllTargetsWasHit;

        return LaserStatusCode.LevelSolved;
    }


    private boolean DoesLaserHitWall(Point coordinates) {
        int size = configuration.getLengthOfBoard();
        return (coordinates.x >= size || coordinates.x < 0 || coordinates.y >= size || coordinates.y < 0);
    }

    private LaserShot initializeLaser() {
        LaserPiece laserPiece = (LaserPiece) configuration.findFirstPiece(LaserPiece.class);

        if (laserPiece == null) return null;

        return configureLaserShot(laserPiece);
    }

    private LaserShot configureLaserShot(LaserPiece laserPiece) {
        LaserShot laser = new LaserShot();

        Orientation orientation = configuration.getOrientationOf(laserPiece);
        Point coordinates = configuration.positionOfPiece(laserPiece);

        laser.setOrientation(orientation);
        laser.setCoordinates(coordinates);
        laser.moveToNextPosition();

        return laser;
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public void setConfiguration(Board configuration) {
        this.configuration = configuration;
    }
}
