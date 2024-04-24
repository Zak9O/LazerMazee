package Main;
import Main.Campaign.Campaign;
import Main.Level.Level;
import Main.Pieces.Piece;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class JsonFileWriter {
    private final String fileName;
    private GameData gameData;
    public JsonFileWriter(String fileName) {
        this.fileName = fileName;
    }

    public void setGameData(Level level, Board configuration, List<Piece> inventory, GameModes gameMode, Campaign campaign) {
        this.gameData = new GameData(level,configuration,inventory,gameMode,campaign);
    }
    public void setGameData(GameData gameData) {
        this.gameData = gameData;
    }
    public void write() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        String currentDir = System.getProperty("user.dir");
        String relPath = "src/main/java/Main/Saves";
        String fullPath = currentDir + File.separator + relPath;
        objectMapper.writeValue(new File(fullPath,this.fileName + ".json"),this.gameData);
    }
}
