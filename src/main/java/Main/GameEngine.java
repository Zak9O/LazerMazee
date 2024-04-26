package Main;

import Main.Campaign.Campaign;
import Main.Verifier.*;
import Main.Level.Level;
import Main.Level.PredefinedLevels;
import Main.Pieces.Piece;
import SavedGames.JsonFileReader;
import SavedGames.GameSaver;

import java.io.IOException;
import java.util.List;

import static Main.SaveStatusCodes.GameDataLoaded;

public class GameEngine {

    private Level level;
    private Board configuration;
    private List<Piece> inventory;
    private GameModes gameMode;
    private Campaign campaign;

    public GameModeResult checkLevel() {
        if (this.gameMode == GameModes.CampaignMode) {
            return checkLevelCampaignMode();
        } else if (this.gameMode == GameModes.SpecificLevelMode) {
            return checkLevelSpecificMode();
        }
            else {
            return checkLevelRandomMode();
        }
    }

    private GameModeResult checkLevelCampaignMode() {
        VerificationResult laserResponse = checkConfiguration();
        System.out.println(laserResponse);
        GameModeStatusCode gameModeResponse;
        if ((laserResponse.statusCode == VerificationStatusCode.Ok) & (!this.campaign.checkIfLevelIsLastInCampaign(this.level))) {
            loadNextLevel();
            gameModeResponse = GameModeStatusCode.CampaignLevelSolved;
        } else if ((laserResponse.statusCode == VerificationStatusCode.Ok) & (this.campaign.checkIfLevelIsLastInCampaign(this.level))) {
            gameModeResponse = GameModeStatusCode.CampaignModeCompleted;
        } else if ((laserResponse.statusCode != VerificationStatusCode.Ok) & (campaign.getLives() != 1)) {
            campaign.decreaseLives(1);
            gameModeResponse = GameModeStatusCode.CampaignLevelFailed;
        } else {
            gameModeResponse = GameModeStatusCode.CampaignModeFailed;
        }
        return new GameModeResult(gameModeResponse, laserResponse.laser);
    }

    private GameModeResult checkLevelRandomMode() {
        VerificationResult response = checkConfiguration();
        GameModeStatusCode statusCode;
        if (response.statusCode == VerificationStatusCode.Ok) {
            statusCode =  GameModeStatusCode.RandomLevelCompleted;
        } else {
            statusCode = GameModeStatusCode.RandomLevelFailed;
        }
        return new GameModeResult(statusCode, response.laser);
    }

    private GameModeResult checkLevelSpecificMode() {
        VerificationResult response = checkConfiguration();
        GameModeStatusCode statusCode;
        if (response.statusCode == VerificationStatusCode.Ok) {
            statusCode =  GameModeStatusCode.SpecificLevelCompleted;
        } else {
            statusCode = GameModeStatusCode.SpecificLevelFailed;
        }
        return new GameModeResult(statusCode, response.laser);
    }

    private VerificationResult checkConfiguration() {
        BoardVerifier verifier = new BoardVerifier(configuration, level.getTargetsToHit());

        return verifier.verifyConfiguration();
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

    public void selectGameMode(GameModes gameMode, Campaign campaign) {
        this.gameMode = gameMode;
        this.campaign = campaign;
        this.level = this.campaign.getLevel(1);
    }

    public void selectGameMode(GameModes gameMode, Level level) {
        this.gameMode = gameMode;
        this.level = level;
    }

    public void selectGameMode(GameModes gameMode, Difficulty difficulty) {
        this.gameMode = gameMode;
        this.level = PredefinedLevels.getRandomLevelOfDifficulty(difficulty);
    }

    public GameModes getGameMode() {
        return this.gameMode;
    }

    public void loadNextLevel() {
        this.level = this.campaign.nextLevel();
    }

    public void setCampaign(Campaign campaign) {
        this.campaign = campaign;
    }

    public Campaign getCampaign() {
        return this.campaign;
    }

    public void setInventory(List<Piece> inventory) {
        this.inventory = inventory;
    }

    public List<Piece> getInventory() {
        return this.inventory;
    }

    public SaveStatusCodes saveData(String fileName) {
        //TODO Take into account if SaveStatusCode is SaveError in UI
        GameData data = new GameData(level, configuration, inventory, gameMode, campaign);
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
        this.configuration = data.getConfiguration();
        this.inventory = data.getInventory();
        this.campaign = data.getCampaign();
        this.gameMode = data.getGameMode();
        this.level = data.getLevel();
    }


}
