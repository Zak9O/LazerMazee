package View.Views;

import View.Controllers.SceneLevelChooseController;
import View.Views.SceneLevelChoose;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class SceneStart {

    private Stage primaryStage;
    private Scene startScene;

    public SceneStart(Stage primarystage) {
        this.primaryStage = primarystage;
        startScene = createStartScene();
    }

    private Scene createStartScene() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);
        Button startButton = new Button("Start Game");
        grid.add(startButton, 0, 0);

        Scene scene = new Scene (grid, 300, 275);

        startButton.setOnMouseClicked(event -> {

            SceneLevelChoose sceneLevel = new SceneLevelChoose(primaryStage, new SceneLevelChooseController());
            primaryStage.setScene(sceneLevel.getLevelScene());

        });

        return scene;

    }

    public Scene getStartScene() {
        return startScene;
    }

    public void setStartScene(Scene startScene) {
        this.startScene = startScene;
    }
}
