package View.Views;

import Main.Campaign.Campaign;
import Main.Campaign.PredefinedCampaigns;
import Main.Difficulty;
import Main.GameModes;
import Main.Level.Level;
import Main.Level.PredefinedLevels;

import View.Controllers.*;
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

import java.util.ArrayList;
import java.util.List;

public class LevelChoosePane extends AnchorPane {

    private static final int MENU_BUTTOM_START_X = 50;
    private static final int MENU_BUTTOM_START_Y = 100;
    private Stage primaryStage;
    private Scene levelScene;
    private final SceneLevelChooseController controller;
    private final GameState gameState;

    private List<LaserGameButtons> buttons;

    private LaserMazeSubScenes CampaignSubScene;
    private LaserMazeSubScenes RandomLevelSubScene;
    private LaserMazeSubScenes specificLevelSubScene;
    private LaserMazeSubScenes subSceneToHide;
    private LaserMazeSubScenes OnlineModeSubScene;


    public LevelChoosePane(Stage primaryStage, SceneLevelChooseController controller) {

        this.controller = controller;
        this.primaryStage = primaryStage;
        gameState = new GameState();

        buttons = new ArrayList<>();

        createBackground(this);
        createButtons();
        createSubsScenes();
        createHeaderLabel();

    }

    private void createSubsScenes() {
        createCampaignSubScene();
        createRandomLevelSubScene();
        createSpecificLevelSubScene();
        createOnlineModeSubScene();
    }

    private void createOnlineModeSubScene() {
        OnlineModeSubScene = new LaserMazeSubScenes();
        this.getChildren().add(OnlineModeSubScene);
    }

    private void createSpecificLevelSubScene() {
        specificLevelSubScene = new LaserMazeSubScenes();
        this.getChildren().add(specificLevelSubScene);

        InfoLabel specificLabel = new InfoLabel("Choose a level");
        specificLabel.setLayoutX(110);
        specificLabel.setLayoutY(49);
        specificLabel.setLabelFont(35);

        specificLevelSubScene.getPane().getChildren().add(specificLabel);

        ScrollPane levelScrollPane = createScrollPane(createLevelButtons());
        levelScrollPane.setPrefHeight(300);
        levelScrollPane.setPrefWidth(200);
        levelScrollPane.setLayoutX(200);
        levelScrollPane.setLayoutY(200);

        specificLevelSubScene.getPane().getChildren().add(levelScrollPane);



    }

    private void createRandomLevelSubScene() {
        RandomLevelSubScene = new LaserMazeSubScenes();
        this.getChildren().add(RandomLevelSubScene);


        InfoLabel randomLabel = new InfoLabel("Choose a difficulty");
        randomLabel.setLayoutX(110);
        randomLabel.setLayoutY(25);
        randomLabel.setLabelFont(35);

        RandomLevelSubScene.getPane().getChildren().add(randomLabel);

        LaserGameComboBoxes <Difficulty> randomComboBox = createRandomComboBox();
        randomComboBox.setLayoutX(200);
        randomComboBox.setLayoutY(200);

        RandomLevelSubScene.getPane().getChildren().add(randomComboBox);
    }

    private void createCampaignSubScene() {
        CampaignSubScene = new LaserMazeSubScenes();
        this.getChildren().add(CampaignSubScene);

        InfoLabel campaignLabel = new InfoLabel("Choose a difficulty");
        campaignLabel.setLayoutX(110);
        campaignLabel.setLayoutY(25);
        campaignLabel.setLabelFont(35);

        CampaignSubScene.getPane().getChildren().add(campaignLabel);

        LaserGameComboBoxes <Campaign> campaignComboBox = createCampaignComboBox();
        campaignComboBox.setLayoutX(200);
        campaignComboBox.setLayoutY(200);

        CampaignSubScene.getPane().getChildren().add(campaignComboBox);
    }

    private void createButtons() {

        createReturnButton();
        createCampaignButton();
        createRandomButton();
        createSpecificLevelButton();
        createOnlineModeButton();

    }

    private void createOnlineModeButton() {
        LaserGameButtons onlineModeButton = new LaserGameButtons("Online Mode");
        addMenuButton(onlineModeButton);

        onlineModeButton.setOnAction(e -> {
            showSubScene(OnlineModeSubScene);
        });
    }

    private void createReturnButton() {
        LaserGameButtons returnButton = new LaserGameButtons("Return");
        addMenuButton(returnButton);

        returnButton.setOnAction(e -> {
            this.primaryStage.getScene().setRoot(new SceneStartPane(primaryStage).getAnchorPaneRoot());
        });
    }

    public void showSubScene(LaserMazeSubScenes subScene) {
        if (subSceneToHide != null) {
            System.out.println(subSceneToHide);
            subSceneToHide.moveSubScene();
        }
        subScene.moveSubScene();
        subSceneToHide = subScene;

    }

    private void addMenuButton(LaserGameButtons button) {
        button.setLayoutX(MENU_BUTTOM_START_X);
        button.setLayoutY(MENU_BUTTOM_START_Y + buttons.size() * 100);
        buttons.add(button);
        this.getChildren().add(button);
    }


    private void createSpecificLevelButton() {
        LaserGameButtons specificLevelButton = new LaserGameButtons("Specific Level");
        addMenuButton(specificLevelButton);

        specificLevelButton.setOnAction(e -> {
            showSubScene(specificLevelSubScene);
        });


    }

    private void createRandomButton() {
        LaserGameButtons randomButton = new LaserGameButtons("Random Level");
        addMenuButton(randomButton);

        randomButton.setOnAction(e -> {
            showSubScene(RandomLevelSubScene);
        });

    }

    private void createCampaignButton() {
        LaserGameButtons campaignButton = new LaserGameButtons("Campaign");
        addMenuButton(campaignButton);

        campaignButton.setOnAction(e -> {
            showSubScene(CampaignSubScene);
        });
    }

    public GridPane createLevelScene() {
        GridPane grid = createGridPane();
        Label headerLabel = createHeaderLabel();
        VBox levelButtons = createLevelButtons();
        ScrollPane levelScrollPane = createScrollPane(levelButtons);

        grid.add(headerLabel, 0, 0, GridPane.REMAINING, 1); // Add the header label at the top
        grid.add(levelScrollPane, 0, 2); // Add the scroll pane below the mode buttons
        return grid;
    }

    private GridPane createGridPane() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);
        return grid;
    }

    private Label createHeaderLabel() {
        InfoLabel headerLabel = new InfoLabel("Choose a Game Mode");

        headerLabel.setAlignment(Pos.CENTER);
        headerLabel.setLabelFont(80);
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
            ScenePlayGame scenePlayGame = new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(level), gameState);
            primaryStage.setScene(scenePlayGame.getScenePlayGame());
        });
        return levelButton;

//        Button levelButtonSandbox = new Button("Level " + levelNumber);
//        levelButtonSandbox.setOnMouseClicked(event -> {
//            Level level = PredefinedLevels.stringToLevel(levelButtonSandbox.getText()); //TODO: Move this logic to controller
//            ScenePlayGameSandbox scenePlayGameSandbox = new ScenePlayGameSandbox(primaryStage, new ScenePlayGameSandboxController(level), gameState);
//            primaryStage.setScene(scenePlayGameSandbox.getScenePlayGame());
//        });
//        return levelButtonSandbox;
    }

    private ScrollPane createScrollPane(VBox content) {
        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        return scrollPane;
    }


    private LaserGameComboBoxes<Campaign> createCampaignComboBox() {
        LaserGameComboBoxes<Campaign> campaignComboBox = new LaserGameComboBoxes<Campaign>("Campaign");
        List<Campaign> predefinedCampaigns = PredefinedCampaigns.getPredefinedCampaigns();
        campaignComboBox.setItems(FXCollections.observableArrayList(predefinedCampaigns));
        campaignComboBox.setPromptText("CAMPAIGN");

        campaignComboBox.setOnAction(event -> {
            Campaign selectedCampaign = campaignComboBox.getTypedValue();
            GameState gameState = new GameState();
            gameState.setCampaign(selectedCampaign);
            controller.getGameEngine().selectGameMode(GameModes.CampaignMode, selectedCampaign);
            Level firstCampaignLevel = controller.getGameEngine().getLevel();
            ScenePlayGame scenePlayGame = new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(firstCampaignLevel), gameState);
            primaryStage.setScene(scenePlayGame.getScenePlayGame());
        });
        return campaignComboBox;
    }

    private LaserGameComboBoxes<Difficulty> createRandomComboBox() {
        LaserGameComboBoxes<Difficulty> difficultyRandomComboBox = new LaserGameComboBoxes<Difficulty>("Campaign");
        difficultyRandomComboBox.setItems(FXCollections.observableArrayList(Difficulty.values()));
        difficultyRandomComboBox.setPromptText("RANDOM");

        difficultyRandomComboBox.setOnAction(event -> {
            Difficulty selectedDifficulty = difficultyRandomComboBox.getTypedValue();
            controller.getGameEngine().selectGameMode(GameModes.RandomLevelMode, selectedDifficulty);
            Level randomLevel = controller.getGameEngine().getLevel();
            ScenePlayGame scenePlayGame = new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(randomLevel), gameState);
            primaryStage.setScene(scenePlayGame.getScenePlayGame());
        });
        return difficultyRandomComboBox;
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