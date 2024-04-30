package SavedGames;
import Main.GameData;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;

public class JsonFileReader {
    private final String fileName;
    private GameData gameData;
    public JsonFileReader(String fileName) {
        this.fileName = fileName;
    }
    public void read() throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        String currentDir = System.getProperty("user.dir");
        String relPath = "src/main/java/SavedGames";
        String fullPath = currentDir + File.separator + relPath;
        File file = new File(fullPath, this.fileName + ".json");
        this.gameData = objectMapper.readValue(file, GameData.class);
    }

    public GameData getGameData() {
        return gameData;
    }

}
