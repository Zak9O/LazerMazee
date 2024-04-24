package Main;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
public class JsonFileReader {
    private GameData gameData;
    private final String fileName;
    public JsonFileReader(String fileName) {
        this.fileName = fileName;
    }
    public void read() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        String currentDir = System.getProperty("user.dir");
        String relPath = "src/main/java/Main/Saves";
        String fullPath = currentDir + File.separator + relPath;
        File file = new File(fullPath, this.fileName + ".json");
        this.gameData = objectMapper.readValue(file, GameData.class);
    }

    public GameData getGameData() {
        return gameData;
    }

    public void setGameData(GameData gameData) {
        this.gameData = gameData;
    }
}
