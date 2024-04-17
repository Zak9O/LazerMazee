package View.Views;

import Main.Level.Level;
import Main.Level.PredefinedLevels;

import View.Controllers.PlayGameController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.Random;

public class SceneLevelChoose {

    private Stage primaryStage;
    private Scene levelScene;
    public SceneLevelChoose(Stage primaryStage) {
        this.primaryStage = primaryStage;
        levelScene = createLevelScene();
    }

    public Scene createLevelScene() {
        GridPane grid = createGridPane();
        Label headerLabel = createHeaderLabel(); // Create the header label
        HBox modeButtons = createModeButtons();
        VBox levelButtons = createLevelButtons();
        ScrollPane scrollPane = createScrollPane(levelButtons);

        grid.add(headerLabel, 0, 0, GridPane.REMAINING, 1); // Add the header label at the top
        grid.add(modeButtons, 0, 1); // Add mode buttons below the header label
        grid.add(scrollPane, 0, 2); // Add the scroll pane below the mode buttons

        return new Scene(grid, 300, 275);
    }

    private GridPane createGridPane() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);
        return grid;
    }

    private Label createHeaderLabel() {
        Label headerLabel = new Label("Levels");
        headerLabel.setAlignment(Pos.CENTER);
        headerLabel.setFont(Font.font(Font.getDefault().getName(), FontWeight.BOLD, 80));
        return headerLabel;
    }

    private VBox createLevelButtons() {
        VBox levelButtons = new VBox(10);
        levelButtons.setAlignment(Pos.CENTER);
        levelButtons.setPrefWidth(200);

        for (int i = 1; i <= PredefinedLevels.values().length; i++) {
            Button levelButton = createLevelButton(i);
            levelButtons.getChildren().add(levelButton);
        }

        return levelButtons;
    }

    private Button createLevelButton(int levelNumber) {
        Button levelButton = new Button("Level " + levelNumber);
        levelButton.setOnMouseClicked(event -> {
            Level level = PredefinedLevels.stringToLevel(levelButton.getText());
            ScenePlayGame scenePlayGame = new ScenePlayGame(primaryStage, new PlayGameController(level));
            primaryStage.setScene(scenePlayGame.getScenePlayGame());
        });
        return levelButton;
    }

    private ScrollPane createScrollPane(VBox content) {
        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        return scrollPane;
    }

    private HBox createModeButtons() {
        HBox modeButtons = new HBox(10); // Horizontal box to hold mode buttons
        modeButtons.setAlignment(Pos.CENTER);

        Button campaignButton = new Button("Campaign");
        campaignButton.setOnAction(event -> {
            // TODO: Make this action
        });

        Button randomButton = new Button("Random");
        randomButton.setOnMouseClicked(event -> {
            Level randomLevel = createRandomLevelScene();
            System.out.println("The random level is: " + randomLevel);
            ScenePlayGame scenePlayGame = new ScenePlayGame(primaryStage, new PlayGameController(randomLevel));
            System.out.println("The scenePlayGame is: " + scenePlayGame);
            primaryStage.setScene(scenePlayGame.getScenePlayGame());
        });

        modeButtons.getChildren().addAll(campaignButton, randomButton);
        return modeButtons;
    }

    private Level createRandomLevelScene() {
        Random random = new Random();
        int randomIndex = random.nextInt(PredefinedLevels.values().length);
        return Level.getLevel(randomIndex);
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




