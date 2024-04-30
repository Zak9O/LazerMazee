package SavedGames;

import Model.GameEngine.GameData;
import java.io.IOException;

public class GameSaver {

  public static SaveStatusCodes saveGame(String fileName, GameData data) {
    JsonFileWriter writer = new JsonFileWriter(fileName);

    writer.setGameData(
        data.getLevel(),
        data.getConfiguration(),
        data.getInventory(),
        data.getGameMode(),
        data.getCampaign());

    try {
      writer.write();
    } catch (IOException e) {
      return SaveStatusCodes.SaveError;
    }
    return SaveStatusCodes.GameDataSaved;
  }

  public static GameData loadGame(String fileName) {
    JsonFileReader reader = new JsonFileReader(fileName);

    try {
      reader.read();
    } catch (IOException e) {
      return null;
    }

    return reader.getGameData();
  }
}
