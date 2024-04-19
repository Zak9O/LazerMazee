package View.Views;

import Main.Difficulty;
import Main.GameEngine;
import Main.Level.Level;
import Main.Level.PredefinedLevels;

import View.Controllers.ScenePlayGameController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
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

        applyStyling();

    }

    public Scene createLevelScene() {
        AnchorPane root = new AnchorPane();

        Label headerLabel = createHeaderLabel();
        headerLabel.setAlignment(Pos.CENTER);
        AnchorPane.setTopAnchor(headerLabel, 20.0);
        AnchorPane.setLeftAnchor(headerLabel, 0.0);
        AnchorPane.setRightAnchor(headerLabel, 0.0);

        VBox vb = createModeButtons();
        vb.setAlignment(Pos.CENTER);
        AnchorPane.setLeftAnchor(vb,0.0);
        AnchorPane.setTopAnchor(vb,0.0);
        AnchorPane.setBottomAnchor(vb,0.0);
        AnchorPane.setRightAnchor(vb,0.0);
        root.getChildren().addAll(headerLabel, vb);


        levelScene = new Scene(root, 800, 600);
        return levelScene;
    }

    private Label createHeaderLabel() {
        Label headerLabel = new Label("Levels");
        headerLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        return headerLabel;
    }


    private VBox createLevelButtons() {
        VBox levelButtons = new VBox(10);
        levelButtons.setAlignment(Pos.CENTER);
        levelButtons.setPrefWidth(200);
        levelButtons.setStyle("-fx-background-color: rgba(0,0,0,0.27)");


        for (int i = 1; i <= PredefinedLevels.getPredefinedLevels().size(); i++) {
            Button levelButton = createLevelButton(i);
            levelButtons.getChildren().add(levelButton);
        }

        return levelButtons;
    }

    private Button createLevelButton(int levelNumber) {
        Button levelButton = new Button("Level " + levelNumber);
        levelButton.setOnAction(event -> {
            Level level = PredefinedLevels.stringToLevel(levelButton.getText());
            Level levelReset = level;
            ScenePlayGame scenePlayGame = new ScenePlayGame(primaryStage, new ScenePlayGameController(level, levelReset));
            primaryStage.setScene(scenePlayGame.getScenePlayGame());
        });
        return levelButton;
    }

    private ScrollPane createScrollPane(VBox content) {
        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        return scrollPane;
    }

    private VBox createModeButtons() {
        Button campaignButton = createCampaignButton();
        Button randomButton = createRandomLevelButton();
        MenuButton selectLevelMenuButton = createLevelMenuButton();

        campaignButton.setPrefSize(200,50);
        randomButton.setPrefSize(200,50);
        selectLevelMenuButton.setPrefSize(200,50);

        VBox vb = new VBox(3);
        vb.getChildren().addAll(campaignButton,randomButton,selectLevelMenuButton);

        return vb;

    }


    private Button createCampaignButton() {
        Button campaignButton = new Button("Campaign");
        campaignButton.setOnAction(event -> {
            // TODO: Implement action for campaign button
        });
        return campaignButton;
    }

    private Button createRandomLevelButton() {
        Button randomButton = new Button("Random");
        randomButton.setOnAction(event -> {
            Level randomLevel = createRandomLevelScene();
            Level levelReset = randomLevel;
            ScenePlayGame scenePlayGame = new ScenePlayGame(primaryStage, new ScenePlayGameController(randomLevel, levelReset));
            System.out.println("The scenePlayGame is: " + scenePlayGame);
            primaryStage.setScene(scenePlayGame.getScenePlayGame());
        });
        return randomButton;
    }


    private MenuButton createLevelMenuButton() {
        MenuButton levelMenuButton = new MenuButton("Any Level");
        levelMenuButton.getStyleClass().add("Menu-button");
        for (int i = 1; i <= PredefinedLevels.getPredefinedLevels().size(); i++) {
            MenuItem menuItem = new MenuItem("Level " + i);
            int finalI = i;
            menuItem.setOnAction(event -> {
                Level level = PredefinedLevels.stringToLevel("Level " + finalI);
                Level levelReset = level;
                ScenePlayGame scenePlayGame = new ScenePlayGame(primaryStage, new ScenePlayGameController(level, levelReset));
                primaryStage.setScene(scenePlayGame.getScenePlayGame());
            });
            levelMenuButton.getItems().add(menuItem);
        }
        return levelMenuButton;
    }


    private Level createRandomLevelScene() {
        Random random = new Random();
        int randomIndex = random.nextInt(PredefinedLevels.getPredefinedLevels().size());
        return PredefinedLevels.getRandomLevelOfDifficulty(Difficulty.EASY);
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

    public void applyStyling() {
        levelScene.getStylesheets().add(getClass().getResource("/styling.css").toString());
    }

}