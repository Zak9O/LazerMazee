package Main;

import Main.Level.Level;
import Main.Level.PredefinedLevels;
import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;

import java.awt.*;
import java.util.List;

public class GameEngine {

    private Level level;
    private Board configuration;
    private List<Piece> inventory;
    private GameModes gameMode;
    private int currentLevel;
    private int lives;
    private int targetsHit = 0;
    private Campaign campaign;

    public GameModeStatusCode checkLevel(GameModes mode) {
        if (mode == GameModes.CampaignMode) {
            return checkLevelCampaignMode();
        }
        else {
            return checkLevelRandomMode();
        }
    }

    public GameModeStatusCode checkLevelCampaignMode() {
        LaserStatusCode response = isSolutionCorrect(null);
        System.out.println(response);
        GameModeStatusCode response1;
        if ((response == LaserStatusCode.LevelIsSolved) & (this.level != campaign.getLevel(campaign.getNumberOfLevels()-1))) {
            loadNextLevel();
            response1 =  GameModeStatusCode.CampaignLevelSolved;
        }
        else if ((response == LaserStatusCode.LevelIsSolved) & (this.level == campaign.getLevel(campaign.getNumberOfLevels()-1))) {
            System.out.println("test");
            response1 =  GameModeStatusCode.CampaignModeCompleted;
        }
        else if ((response != LaserStatusCode.LevelIsSolved) & (campaign.getLives() != 1)) {
            System.out.println(campaign.getCurrentLevel());
            campaign.decreaseLives(1);
            System.out.println("test");
            response1 =  GameModeStatusCode.CampaignLevelFailed;
        }
        else {
            response1 = GameModeStatusCode.CampaignModeFailed;
        }
        return response1;
    }

    public GameModeStatusCode checkLevelRandomMode() {
        LaserStatusCode response = isSolutionCorrect(null);
        if (response == LaserStatusCode.LevelIsSolved) {
            return GameModeStatusCode.RandomLevelCompleted;
        }
        else {
            return GameModeStatusCode.RandomLevelFailed;
        }
    }

    public LaserStatusCode isSolutionCorrect(LaserShot initLaser) {

        LaserStatusCode statusCode = shootLaser(initLaser);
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
        System.out.println(laser.getCoordinates());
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
    public void selectGameMode(GameModes gameMode, int campaign) {
        this.setGameMode(gameMode);
        this.campaign = PredefinedCampaigns.getPredefinedCampaigns().get(campaign-1);
        this.level = this.campaign.getLevel(1);
    }
    public void selectGameMode(GameModes gameMode, Difficulty difficulty) {
        this.setGameMode(gameMode);
        this.setLevel(PredefinedLevels.getRandomLevelOfDifficulty(difficulty));
    }


    public void loadNextLevel() {
        this.level = this.campaign.nextLevel();
    }

    public void setCampaign(int campaign) {
        this.campaign = PredefinedCampaigns.getPredefinedCampaigns().get(campaign-1);
    }
    public void setLives(int lives) {
        this.lives = lives;
    }

    public int getLives() {
        return this.lives;
    }

    public GameModes getGameMode() {
        return gameMode;
    }

    public void decreaseLives(int lives) {
        this.lives = this.lives - lives;
    }
    public Campaign getCampaign() {
        return this.campaign;
    }
    public int getLevelNumber() {
        Level currentLevel = getLevel();

        List<Level> predefinedLevels = PredefinedLevels.getPredefinedLevels();

        for (int i = 0; i < predefinedLevels.size(); i++) {
            if (predefinedLevels.get(i) == currentLevel) {
                return i + 1;
            }
        }
        return -1;
    }

    public Board getConfiguration () {
        return this.configuration;
    }

}
