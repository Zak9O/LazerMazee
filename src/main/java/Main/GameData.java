package Main;

import Main.Boards.Board;
import Main.Boards.StandardBoard;
import Main.Campaign.Campaign;
import Main.Level.Level;
import Main.Pieces.Piece;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.List;

public class GameData {
    @JsonProperty("level")
    private Level level;

    @JsonProperty("configuration")
    private StandardBoard configuration;

    @JsonProperty("inventory")
    private List<Piece> inventory;

    @JsonProperty("gameMode")
    private GameMode gameMode;

    @JsonProperty("campaign")
    private Campaign campaign;

    @JsonCreator
    public GameData(@JsonProperty("level") Level level,
                    @JsonProperty("configuration") StandardBoard configuration,
                    @JsonProperty("inventory") List<Piece> inventory,
                    @JsonProperty("gameMode") GameMode gameMode,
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

    public StandardBoard getConfiguration() {
        return configuration;
    }

    public void setConfiguration(StandardBoard configuration) {
        this.configuration = configuration;
    }

    public List<Piece> getInventory() {
        return inventory;
    }

    public void setInventory(List<Piece> inventory) {
        this.inventory = inventory;
    }

    public GameMode getGameMode() {
        return gameMode;
    }


    public Campaign getCampaign() {
        return campaign;
    }
}
