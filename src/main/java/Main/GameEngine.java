package Main;

import Main.Boards.Board;
import Main.Campaign.Campaign;
import Main.Verifier.*;
import Main.Level.Level;
import Main.Level.PredefinedLevels;
import Main.Pieces.Piece;
import SavedGames.GameSaver;

import java.util.List;

import static Main.SaveStatusCodes.GameDataLoaded;

public class GameEngine {

    private Level level;
    private Board configuration;
    private List<Piece> inventory;
    private GameModes gameMode;
    private Campaign campaign;

    public GameModeResult checkLevel() {
        if (gameMode == GameModes.CampaignMode) {
            return checkLevelCampaignMode();
        } else if (gameMode == GameModes.SpecificLevelMode) {
            return checkLevelSpecificMode();
        } else if (gameMode == GameModes.SandboxMode) {
            return checkSandboxLevel();
        } else {
            return checkLevelRandomMode();
        }
    }

    private GameModeResult checkLevelCampaignMode() {
        VerificationResult laserResponse = checkConfiguration();
        GameModeStatusCode gameModeResponse;

        if (laserResponse.statusCode.isOk()) {
            if (campaign.checkIfLevelIsLastInCampaign(level)) {
                gameModeResponse = GameModeStatusCode.CampaignModeCompleted;
            } else {
                loadNextLevel();
                gameModeResponse = GameModeStatusCode.CampaignLevelSolved;
            }
        } else {
            if (campaign.isLivesPositive()) {
                campaign.decreaseLives(1);
                gameModeResponse = GameModeStatusCode.CampaignLevelFailed;
            } else {
                gameModeResponse = GameModeStatusCode.CampaignModeFailed;
            }
        }
        return new GameModeResult(gameModeResponse, laserResponse.laser);
    }

    private GameModeResult checkLevelRandomMode() {
        VerificationResult response = checkConfiguration();
        GameModeStatusCode statusCode;
        if (response.statusCode == VerificationStatusCode.Ok) {
            statusCode = GameModeStatusCode.RandomLevelCompleted;
        } else {
            statusCode = GameModeStatusCode.RandomLevelFailed;
        }
        return new GameModeResult(statusCode, response.laser);
    }

    private GameModeResult checkLevelSpecificMode() {
        VerificationResult response = checkConfiguration();
        GameModeStatusCode statusCode;
        if (response.statusCode == VerificationStatusCode.Ok) {
            statusCode = GameModeStatusCode.SpecificLevelCompleted;
        } else {
            statusCode = GameModeStatusCode.SpecificLevelFailed;
        }
        return new GameModeResult(statusCode, response.laser);
    }

    private VerificationResult checkConfiguration() {
        BoardVerifier verifier = new BoardVerifier(configuration, level.getTargetsToHit());

        return verifier.verifyConfiguration();
    }

    public VerificationResult getVerificationResult() {
        return checkConfiguration();
    }

    public Level getLevel() {
        return level;
    }

    public void setConfiguration(Board configuration) {
        this.configuration = configuration;
    }

    public Board getConfiguration() {
        return configuration;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public void setGameMode(GameModes gameMode) {
        this.gameMode = gameMode;
    }

    public void selectGameMode(GameModes gameMode, Campaign campaign) {
        this.gameMode = gameMode;
        this.campaign = campaign;
        level = campaign.getLevel(1);
    }

    public void selectGameMode(GameModes gameMode, Level level) {
        this.gameMode = gameMode;
        this.level = level;
    }

    public void selectGameMode(GameModes gameMode, Difficulty difficulty) {
        this.gameMode = gameMode;
        level = PredefinedLevels.getRandomLevelOfDifficulty(difficulty);
    }

    public GameModes getGameMode() {
        return gameMode;
    }

    public void loadNextLevel() {
        level = campaign.nextLevel();
    }

    public void setCampaign(Campaign campaign) {
        this.campaign = campaign;
    }

    public Campaign getCampaign() {
        return campaign;
    }

    public void setInventory(List<Piece> inventory) {
        this.inventory = inventory;
    }

    public List<Piece> getInventory() {
        return inventory;
    }

    public SaveStatusCodes saveData(String fileName) {
        //TODO Take into account if SaveStatusCode is SaveError in UI
        GameData data = new GameData(PredefinedLevels.getPredefinedLevels().get(level.getId() - 1), configuration, inventory, gameMode, campaign);
        return GameSaver.saveGame(fileName, data);
    }

    public SaveStatusCodes loadData(String fileName) {
        //TODO Take into account if SaveStatusCode is LoadError in UI
        GameData data = GameSaver.loadGame(fileName);
        if (data == null) return SaveStatusCodes.GameDataLoadError;
        extractFromGameData(data);
        return GameDataLoaded;
    }

    private void extractFromGameData(GameData data) {
        configuration = data.getConfiguration();
        inventory = data.getInventory();
        campaign = data.getCampaign();
        gameMode = data.getGameMode();
        level = data.getLevel();
    }

    private GameModeResult checkSandboxLevel() {
        VerificationResult response = checkConfiguration();
        GameModeStatusCode statusCode;
        if (response.statusCode == VerificationStatusCode.Ok) {
            statusCode = GameModeStatusCode.SandboxLevelCompleted;
        } else {
            statusCode = GameModeStatusCode.SandboxLevelFailed;
        }
        return new GameModeResult(statusCode, response.laser);
    }

}
