package View;

import Main.Level.Level;
import Main.Level.PredefinedLevels;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SceneLevelChoose {

    private Stage primaryStage;
    private Scene levelScene;
    public SceneLevelChoose(Stage primaryStage) {
        this.primaryStage = primaryStage;
        levelScene = createLevelScene();
    }

    public Scene createLevelScene() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);
        Label headerLabel = new Label("Levels");
        grid.add(headerLabel, 0, 0);

        VBox levelButtons = new VBox(10);
        levelButtons.setAlignment(Pos.CENTER);
        levelButtons.setPrefWidth(200);

        for (int i = 1; i <= 100; i++) {
            Button levelButton = new Button("Level " + i);
            levelButton.setOnMouseClicked(event -> {
                Level level = PredefinedLevels.stringToLevel(levelButton.getText());
                System.out.println(level);
                System.out.println(level.getInitialBoard());
                ScenePlayGame scenePlayGame = new ScenePlayGame(level, primaryStage);
                primaryStage.setScene(scenePlayGame.getScenePlayGame());
            });
            levelButtons.getChildren().add(levelButton);
        }

        // Put the VBox inside a ScrollPane
        ScrollPane scrollPane = new ScrollPane(levelButtons);
        scrollPane.setFitToWidth(true); // Allow horizontal scrolling

        // Add the ScrollPane to the grid
        grid.add(scrollPane, 0, 1);

        return new Scene(grid, 300, 275);

    }

    public Scene getLevelScene() {
        return levelScene;
    }

    public void setLevelScene(Scene levelScene) {
        this.levelScene = levelScene;
    }

    public Stage getPrimaryStage() {
        return primaryStage;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }
}




