package Main;

import Main.Level.Level;
import Main.Level.PredefinedLevels;
import Main.Pieces.Piece;
import java.util.Random;
import Main.Level.PredefinedLevels;
import Main.Pieces.*;

import java.awt.*;
import java.util.List;
import static Main.Difficulty;
public class GameEngine {

    private Level level;
    private Board configuration;
    private List<Piece> inventory;
    private GameModes gameMode;
    private int currentLevel;
    private int lives;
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

        Piece pieceAtLaserShotPosition = configuration.getPiece(laser.getCoordinates());

        if (pieceAtLaserShotPosition != null)
            return laserShotCollidesWithPiece(laser, pieceAtLaserShotPosition);

        laser.moveToNextPosition();
        return shootLaser(laser);
    }

    private LaserStatusCode laserShotCollidesWithPiece(LaserShot laser, Piece piece) {
        Orientation pieceOrientation = configuration.getOrientationOf(piece);

        LaserShot[] laserShots = piece.hitByLaser(pieceOrientation, laser);

        LaserStatusCode[] statusCodes = new LaserStatusCode[laserShots.length];

        for (int i = 0; i < laserShots.length; i++) {
            LaserShot laserShot = laserShots[i];

            LaserStatusCode statusCode = handleLaser(laserShot, piece);

            statusCodes[i] = statusCode;
        }

        return considerStatusCodes(statusCodes);
    }

    private static LaserStatusCode considerStatusCodes(LaserStatusCode[] statusCodes) {
        for (LaserStatusCode statusCode : statusCodes) {
            boolean isStatusCodeBad = statusCode != LaserStatusCode.TargetHit;
            if (isStatusCodeBad) {
                return statusCode;
            }
        }
        return LaserStatusCode.OK;
    }

    private LaserStatusCode handleLaser(LaserShot laserShot, Piece piece) {
        if (laserShot.getHasCrashed()) {
            return LaserStatusCode.LaserCrashed;
        }

        if (piece instanceof TargetAndMirror) {
            TargetAndMirror targetAndMirrorPiece = (TargetAndMirror) piece;
            if (targetAndMirrorPiece.isATarget() && targetAndMirrorPiece.isTargetHitByLaser()) {
                targetsHit += 1;
                return LaserStatusCode.TargetHit;
            }
        }

        laserShot.moveToNextPosition();
        return shootLaser(laserShot);
    }


    private LaserStatusCode wereAllTargetsAndTokensHit() {
        int TargetsToBeHit = 0;

        List<Piece> pieces = configuration.getPiecesOnBoard();

        for (Piece piece : pieces) {
            if (piece instanceof TargetAndMirror) {
                TargetsToBeHit += 1;
            }
            if (!piece.isHitByLaser()) return LaserStatusCode.NotAllTokensWasHit;
        }

        if (TargetsToBeHit != targetsHit) return LaserStatusCode.NotAllTargetsWasHit;

        return LaserStatusCode.LevelIsSolved;
    }

    private LaserShot initializeLaser() {
        LaserPiece laserPiece = (LaserPiece) configuration.findFirstPiece(LaserPiece.class);

        if (laserPiece == null) return null;

        return configureLaserShot(laserPiece);
    }

    private LaserShot configureLaserShot(LaserPiece laserPiece) {

        Orientation orientation = configuration.getOrientationOf(laserPiece);
        Point coordinates = configuration.positionOfPiece(laserPiece);
        LaserShot laser = new LaserShot(coordinates, orientation);

        laser.moveToNextPosition();

        return laser;
    }

    public Level getLevel() {
        return level;
    }

    public void setConfiguration(Board configuration) {
        this.configuration = configuration;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public void setGameMode(GameModes gameMode) {
        this.gameMode = gameMode;
    }
    public void selectGameMode(GameModes gameMode) {
        this.setGameMode(gameMode);
        this.level = PredefinedLevels.level1;
        this.currentLevel = 1;
        this.lives = 3;
    }
    public void selectGameMode(GameModes gameMode, Difficulty difficulty) {
        this.setGameMode(gameMode);
        this.setLevel(chooseRandomLevel(difficulty));
    }

    public Level chooseRandomLevel(Difficulty difficulty) {
        Random random = new Random();
        List<Level> levels;
        levels.sort(); // sot for difficulity

        if (difficulty.equals(Difficulty.EASY)) {
            int range = PredefinedLevels.getSizeEasy();
            int randomNumber = random.nextInt(range);
            return PredefinedLevels.getEasyLevel(randomNumber);
        }
        else if (difficulty.equals(Difficulty.INTERMEDIATE)) {
            int range = PredefinedLevels.getSizeMedium();
            int randomNumber = random.nextInt(range);
            return PredefinedLevels.getMediumLevel(randomNumber);
        }
        else if (difficulty.equals(Difficulty.ADVANCED)) {

        }
        else {
            int range = PredefinedLevels.getSizeHard();
            int randomNumber = random.nextInt(range);
            return PredefinedLevels.getHardLevel(randomNumber);
        }
    }
    public void loadNextLevel() {
        this.level = PredefinedLevels.values()[currentLevel];
    }


    public void setLives(int lives) {
        this.lives = lives;
    }

    public int getLives() {
        return this.lives;
    }

    public void decreaseLives(int lives) {
        this.lives = this.lives - lives;
    }
    public int getLevelNumber() {
        Level currentLevel = getLevel();

        Level[] predefinedLevels = PredefinedLevels.values();

        for (int i = 0; i < predefinedLevels.length; i++) {
            if (predefinedLevels[i] == currentLevel) {
                return i + 1;
            }
        }
        return -1;
    }
}
