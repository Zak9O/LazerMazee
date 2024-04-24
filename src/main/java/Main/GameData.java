package Main;

import Main.Campaign.Campaign;
import Main.Campaign.PredefinedCampaigns;
import Main.Level.Level;
import Main.Pieces.Piece;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.List;

public class GameData {
    @JsonProperty("level")
    private Level level;

    @JsonProperty("configuration")
    private Board configuration;

    @JsonProperty("inventory")
    private List<Piece> inventory;

    @JsonProperty("gameMode")
    private GameModes gameMode;

    @JsonProperty("campaign")
    private Campaign campaign;

    @JsonCreator
    public GameData(@JsonProperty("level") Level level,
                    @JsonProperty("configuration") Board configuration,
                    @JsonProperty("inventory") List<Piece> inventory,
                    @JsonProperty("gameMode") GameModes gameMode,
                    @JsonProperty("campaign") Campaign campaign) {
        this.level = level;
        this.configuration = configuration;
        this.inventory = inventory;
        this.gameMode = gameMode;
        this.campaign = campaign;
    }

    public Level getLevel() {
        return level;
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    public Board getConfiguration() {
        return configuration;
    }

    public void setConfiguration(Board configuration) {
        this.configuration = configuration;
    }

    public List<Piece> getInventory() {
        return inventory;
    }

    public void setInventory(List<Piece> inventory) {
        this.inventory = inventory;
    }

    public GameModes getGameMode() {
        return gameMode;
    }

    public void setGameMode(GameModes gameMode) {
        this.gameMode = gameMode;
    }

    public Campaign getCampaign() {
        return campaign;
    }
}
