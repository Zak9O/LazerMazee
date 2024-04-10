package View;

import Main.Level.Level;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class ScenePlayGame {
    Level level;
    private Scene scenePlayGame;

    public ScenePlayGame (Level level) {
        this.level = level;
        scenePlayGame = createScenePlayGame();
    }

    private Scene createScenePlayGame() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);
        Button startButton = new Button("Play Game");
        return new Scene (grid, 300, 275);
        //TODO: CHANGE THIS
    }
    
    public Scene getScenePlayGame() {
        return scenePlayGame;
    }

    public void setScenePlayGame(Scene sceneplayGame) {
        this.scenePlayGame = sceneplayGame;
    }
}
