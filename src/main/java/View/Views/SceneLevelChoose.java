package View.Views;

import Main.Campaign.Campaign;
import Main.Campaign.PredefinedCampaigns;
import Main.Difficulty;
import Main.GameModes;
import Main.Level.Level;
import Main.Level.PredefinedLevels;

import View.Controllers.SceneLevelChooseController;
import View.Controllers.ScenePlayGameStandardController;
import View.GameState;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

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
//        Button levelButton = new Button("Level " + levelNumber);
//        levelButton.setOnMouseClicked(event -> {
//            Level level = PredefinedLevels.stringToLevel(levelButton.getText()); //TODO: Move this logic to controller
//            ScenePlayGameStandard scenePlayGameStandard = new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(level), gameState);
//            primaryStage.setScene(scenePlayGameStandard.getScenePlayGame());
//        });
//
//        return levelButton;


        Button levelButtonSandBox = new Button("Level " + levelNumber);
        levelButtonSandBox.setOnMouseClicked(event -> {
            Level level = PredefinedLevels.stringToLevel(levelButtonSandBox.getText()); //TODO: Move this logic to controller
            ScenePlayGameSandbox scenePlayGameSandbox = new ScenePlayGameSandbox(primaryStage, new ScenePlayGameStandardController(level), gameState);
            primaryStage.setScene(scenePlayGameSandbox.getScenePlayGameSandbox());
        });
         return levelButtonSandBox;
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
            ScenePlayGameStandard scenePlayGameStandard = new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(randomLevel), gameState);
            primaryStage.setScene(scenePlayGameStandard.getScenePlayGame());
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
            ScenePlayGameStandard scenePlayGameStandard = new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(firstCampaignLevel), gameState);
            primaryStage.setScene(scenePlayGameStandard.getScenePlayGame());
        });

        // Maybe add sandbox here :)
//        Button buttonSandbox = new Button("Sandbox Mode!");
//        buttonSandbox.setOnAction(event -> {
//                    // add sandbox mode here
//        });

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
}