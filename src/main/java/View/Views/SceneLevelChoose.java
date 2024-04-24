package View.Views;

import Main.Campaign.Campaign;
import Main.Campaign.PredefinedCampaigns;
import Main.Difficulty;
import Main.GameModes;
import Main.Level.Level;
import Main.Level.PredefinedLevels;

import View.Controllers.SceneLevelChooseController;
import View.Controllers.ScenePlayGameController;
import View.GameState;
import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.List;

public class SceneLevelChoose {

    private Stage primaryStage;
    private Scene levelScene;
    private final SceneLevelChooseController controller;
    private final GameState gameState;

    public SceneLevelChoose(Stage primaryStage, SceneLevelChooseController controller) {
        this.controller = controller;
        this.primaryStage = primaryStage;
        this.gameState = new GameState();
        levelScene = createLevelScene();
    }

    public Scene createLevelScene() {
        GridPane grid = createGridPane();
        Label headerLabel = createHeaderLabel();
        HBox modeButtons = createModeDropdowns();
        VBox levelButtons = createLevelButtons();
        ScrollPane levelScrollPane = createScrollPane(levelButtons);

        grid.add(headerLabel, 0, 0, GridPane.REMAINING, 1); // Add the header label at the top
        grid.add(modeButtons, 0, 1); // Add mode buttons below the header label
        grid.add(levelScrollPane, 0, 2); // Add the scroll pane below the mode buttons

        return new Scene(grid, 800, 700);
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
        GridPane.setHalignment(headerLabel, Pos.CENTER.getHpos());
        return headerLabel;
    }

    private VBox createLevelButtons() {
        VBox levelButtons = new VBox(10);
        levelButtons.setAlignment(Pos.CENTER);
        levelButtons.setPrefWidth(200);

        for (int i = 1; i <= PredefinedLevels.getPredefinedLevels().size(); i++) {
            Button levelButton = createLevelButton(i);
            levelButtons.getChildren().add(levelButton);
        }

        return levelButtons;
    }

    private Button createLevelButton(int levelNumber) {
        Button levelButton = new Button("Level " + levelNumber);
        levelButton.setOnMouseClicked(event -> {
            Level level = PredefinedLevels.stringToLevel(levelButton.getText()); //TODO: Move this logic to controller
            ScenePlayGame scenePlayGame = new ScenePlayGame(primaryStage, new ScenePlayGameController(level), gameState);
            primaryStage.setScene(scenePlayGame.getScenePlayGame());
        });
        return levelButton;
    }

    private ScrollPane createScrollPane(VBox content) {
        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        return scrollPane;
    }

    private HBox createModeDropdowns() {
        HBox modeDropdowns = new HBox(10); // Horizontal box to hold mode buttons
        modeDropdowns.setAlignment(Pos.CENTER);

        ComboBox<Difficulty> difficultyComboBox = new ComboBox<>();
        difficultyComboBox.setItems(FXCollections.observableArrayList(Difficulty.values()));
        difficultyComboBox.setPromptText("RANDOM");

        difficultyComboBox.setOnAction(event -> {
            Difficulty selectedDifficulty = difficultyComboBox.getValue();
            controller.getGameEngine().selectGameMode(GameModes.RandomLevelMode, selectedDifficulty);
            Level randomLevel = controller.getGameEngine().getLevel();
            ScenePlayGame scenePlayGame = new ScenePlayGame(primaryStage, new ScenePlayGameController(randomLevel), gameState);
            primaryStage.setScene(scenePlayGame.getScenePlayGame());
        });

        ComboBox<Campaign> campaignComboBox = new ComboBox<>();
        List<Campaign> predefinedCampaigns = PredefinedCampaigns.getPredefinedCampaigns();
        campaignComboBox.setItems(FXCollections.observableArrayList(predefinedCampaigns));
        campaignComboBox.setPromptText("CAMPAIGN");

        campaignComboBox.setOnAction(event -> {
            Campaign selectedCampaign = campaignComboBox.getValue();
            GameState gameState = new GameState();
            gameState.setCampaign(selectedCampaign);
            controller.getGameEngine().selectGameMode(GameModes.CampaignMode, selectedCampaign);
            Level firstCampaignLevel = controller.getGameEngine().getLevel();
            ScenePlayGame scenePlayGame = new ScenePlayGame(primaryStage, new ScenePlayGameController(firstCampaignLevel), gameState);
            primaryStage.setScene(scenePlayGame.getScenePlayGame());
        });

        modeDropdowns.getChildren().addAll(campaignComboBox, difficultyComboBox);
        return modeDropdowns;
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


    public void createBackground(AnchorPane root) {

        Image image = new Image("backgrounds/goblinLaserMaze.png");

        BackgroundImage bgImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);

        Region region1 = new Region();
        region1.setPrefSize(image.getWidth(), image.getHeight());
        region1.setBackground(new Background(bgImage));

        Region region2 = new Region();
        region2.setPrefSize(image.getWidth(), image.getHeight());
        region2.setBackground(new Background(bgImage));
        region2.setTranslateY(image.getHeight());

        root.getChildren().addAll(region1, region2);
        region1.toBack();
        region2.toBack();

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO,
                        new KeyValue(region1.translateYProperty(), 0, Interpolator.LINEAR),
                        new KeyValue(region2.translateYProperty(), image.getHeight(), Interpolator.LINEAR)
                ),
                new KeyFrame(Duration.seconds(15),
                        new KeyValue(region1.translateYProperty(), -image.getHeight(), Interpolator.LINEAR),
                        new KeyValue(region2.translateYProperty(), 0, Interpolator.LINEAR)
                )
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }





}