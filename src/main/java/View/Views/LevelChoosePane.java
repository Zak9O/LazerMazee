package View.Views;

import Main.Campaign.Campaign;
import Main.Campaign.PredefinedCampaigns;
import Main.Difficulty;
import Main.GameModes;
import Main.Level.Level;
import Main.Level.PredefinedBonusLevels;
import Main.Level.PredefinedLevels;

import Main.Level.PredefinedSandboxLevels;
import Main.Models.Game;
import Main.Models.GameStatus;
import Main.Models.Player;
import Main.Multiplayer.OnlineGameController;
import Main.Subscriber.Subscriber;
import View.Controllers.*;
import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

public class LevelChoosePane extends AnchorPane implements Subscriber<Game> {

    private static final int MENU_BUTTOM_START_X = 50;
    private static final int MENU_BUTTOM_START_Y = 100;
    private Stage primaryStage;
    private Scene levelScene;
    private final SceneLevelChooseController controller;

    private List<LaserGameButtons> buttons;

    private LaserMazeSubScenes CampaignSubScene;
    private LaserMazeSubScenes sandboxSubScene;
    private LaserMazeSubScenes RandomLevelSubScene;
    private LaserMazeSubScenes specificLevelSubScene;
    private LaserMazeSubScenes subSceneToHide;
    private LaserMazeSubScenes OnlineModeSubScene;
    private Player player;
    private LaserMazeSubScenes JoinServerSubScene;

    private OnlineGameController onlineGameController;
    List<Player> players;
    private VBox vb;

    private int randomOnlineLevel;


    public LevelChoosePane(Stage primaryStage, SceneLevelChooseController controller) {

        this.controller = controller;
        this.primaryStage = primaryStage;

        buttons = new ArrayList<>();
        player = PlayerState.getInstanceOfPlayer();
        players = new ArrayList<>();

        CustomBackgrounds.createGoblinBackground(this);
        createButtons();
        createSubsScenes();
        createHeaderLabel();
    }

    private void createSubsScenes() {
        createCampaignSubScene();
        createSandboxSubScene();
        createRandomLevelSubScene();
        createSpecificLevelSubScene();
        createOnlineModeSubScene();
        createJoinServerSubScene();
    }

    private void createJoinServerSubScene() {
        JoinServerSubScene = new LaserMazeSubScenes();
        this.getChildren().add(JoinServerSubScene);

        InfoLabel joinServerLabel = new InfoLabel("Finding other Players...");
        joinServerLabel.setLayoutX(110);
        joinServerLabel.setLayoutY(20);
        joinServerLabel.setLabelFont(35);
        joinServerLabel.setBackGroundForLabel();

        JoinServerSubScene.getPane().getChildren().add(joinServerLabel);

        // players = new ArrayList<>();
        vb = createListOfPlayersJoined();
        vb.setLayoutX(50);
        vb.setLayoutY(100);

        JoinServerSubScene.getPane().getChildren().add(vb);

        createRefreshServerButton();
        createStartOnlineGameButton();
    }

    private void createStartOnlineGameButton() {
        LaserGameButtons startGameButton = new LaserGameButtons("Start Game");
        startGameButton.setLayoutX(20);
        startGameButton.setLayoutY(200);
        JoinServerSubScene.getPane().getChildren().add(startGameButton);

        startGameButton.setOnAction(e -> {
            if (players.size() > 1) {

                onlineGameController.startGame();

            }
        });
    }

    private void createRefreshServerButton() {
        LaserGameButtons refreshButton = new LaserGameButtons("Refresh");
        refreshButton.setLayoutX(20);
        refreshButton.setLayoutY(100);
        JoinServerSubScene.getPane().getChildren().add(refreshButton);


        refreshButton.setOnAction(e -> {
            vb = createListOfPlayersJoined();
            vb.setLayoutX(300);
            vb.setLayoutY(100);
            JoinServerSubScene.getPane().getChildren().add(vb);
        });




    }

    private VBox createListOfPlayersJoined() {

        vb = new VBox();
        List<InfoLabel> playerLabels = new ArrayList<>();
        vb.setSpacing(5);
        for (Player p : players) {
            InfoLabel iP = new InfoLabel(p.getName());
            iP.setLabelFont(28);
            iP.setAlignment(Pos.CENTER_LEFT);
            iP.setUnderline(true);
            playerLabels.add(iP);
        }
        vb.getChildren().addAll(playerLabels);

        return vb;
    }

    private void createOnlineModeSubScene() {
        OnlineModeSubScene = new LaserMazeSubScenes();
        this.getChildren().add(OnlineModeSubScene);


        InfoLabel onlineLabel = new InfoLabel("Play Multiplayer!");
        onlineLabel.setLayoutX(110);
        onlineLabel.setLayoutY(20);
        onlineLabel.setLabelFont(35);
        onlineLabel.setBackGroundForLabel();

        TextFlow greetingsPlayer = new TextFlow();
        TextForSubScene textForSubScene = new TextForSubScene(
                "Hello " + player.getName() + "! Welcome to the online mode! To play with \n"
                + "other players, click the button Join Server below."
        );
        textForSubScene.setTextFont(28);
        greetingsPlayer.getChildren().add(textForSubScene);

        greetingsPlayer.setLayoutY(100);
        greetingsPlayer.setLayoutX(60);
        OnlineModeSubScene.getPane().getChildren().addAll(onlineLabel, greetingsPlayer);

        createJoinServerButton();
    }

    private void createJoinServerButton() {

        LaserGameButtons joinServerButton = new LaserGameButtons("Join Server");
        joinServerButton.setLayoutY(200);
        joinServerButton.setLayoutX(200);
        OnlineModeSubScene.getPane().getChildren().add(joinServerButton);

        onlineGameController = OnlineGameController.getInstance();
        onlineGameController.addSubscriber(this);

        joinServerButton.setOnAction(e -> {
            if (player != null) {
                onlineGameController.connectToServer(player);
                showSubScene(JoinServerSubScene);
            }
        });
    }

    private void createSandboxSubScene() {
        sandboxSubScene = new LaserMazeSubScenes();
        this.getChildren().add(sandboxSubScene);

        InfoLabel specificLabel = new InfoLabel("Choose a level");
        specificLabel.setLayoutX(110);
        specificLabel.setLayoutY(20);
        specificLabel.setLabelFont(35);

        ScrollPane sandboxLevelScrollPane = createScrollPane(createSandboxLevelButtons());
        sandboxLevelScrollPane.setPrefHeight(250);
        sandboxLevelScrollPane.setPrefWidth(200);
        sandboxLevelScrollPane.setLayoutX(200);
        sandboxLevelScrollPane.setLayoutY(110);

        sandboxSubScene.getPane().getChildren().addAll(specificLabel, sandboxLevelScrollPane);
    }

    private void createSpecificLevelSubScene() {

        specificLevelSubScene = new LaserMazeSubScenes();
        this.getChildren().add(specificLevelSubScene);

        InfoLabel specificLabel = new InfoLabel("Choose a level");
        InfoLabel standardLevelsLabel = new InfoLabel("Standard levels");
        InfoLabel bonusLevelsLabel = new InfoLabel("Bonus levels");

        specificLabel.setLayoutX(110);
        specificLabel.setLayoutY(20);
        specificLabel.setLabelFont(35);

        standardLevelsLabel.setLayoutX(-10);
        standardLevelsLabel.setLayoutY(60);
        standardLevelsLabel.setLabelFont(20);

        bonusLevelsLabel.setLayoutX(250);
        bonusLevelsLabel.setLayoutY(60);
        bonusLevelsLabel.setLabelFont(20);
        bonusLevelsLabel.setStyle("-fx-alignment: center;");

        specificLevelSubScene.getPane().getChildren().addAll(specificLabel, standardLevelsLabel, bonusLevelsLabel);

        ScrollPane levelScrollPane = createScrollPane(createLevelButtons());
        ScrollPane bonusLevelScrollPane = createScrollPane(createBonusLevelButtons());

        levelScrollPane.setPrefHeight(250);
        levelScrollPane.setPrefWidth(200);
        levelScrollPane.setLayoutX(80);
        levelScrollPane.setLayoutY(110);

        bonusLevelScrollPane.setPrefHeight(250);
        bonusLevelScrollPane.setPrefWidth(200);
        bonusLevelScrollPane.setLayoutX(340);
        bonusLevelScrollPane.setLayoutY(110);

        specificLevelSubScene.getPane().getChildren().addAll(levelScrollPane, bonusLevelScrollPane);
    }

    private void createRandomLevelSubScene() {
        RandomLevelSubScene = new LaserMazeSubScenes();
        this.getChildren().add(RandomLevelSubScene);


        InfoLabel randomLabel = new InfoLabel("Choose a difficulty");
        randomLabel.setLayoutX(110);
        randomLabel.setLayoutY(25);
        randomLabel.setLabelFont(35);

        RandomLevelSubScene.getPane().getChildren().add(randomLabel);

        LaserGameComboBoxes<Difficulty> randomComboBox = createRandomComboBox();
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

        LaserGameComboBoxes<Campaign> campaignComboBox = createCampaignComboBox();
        campaignComboBox.setLayoutX(200);
        campaignComboBox.setLayoutY(200);

        CampaignSubScene.getPane().getChildren().add(campaignComboBox);
    }

    private void createButtons() {

        createReturnButton();
        createCampaignButton();
        createSandBoxButton();
        createRandomButton();
        createSpecificLevelButton();
        createOnlineModeButton();

    }

    private void createOnlineModeButton() {
        LaserGameButtons onlineModeButton = new LaserGameButtons("Online Mode");
        addMenuButton(onlineModeButton);

        onlineModeButton.setOnAction(e -> showSubScene(OnlineModeSubScene));
    }

    private void createSandBoxButton() {
        LaserGameButtons laserGameButton = new LaserGameButtons("Sandbox Mode");
        addMenuButton(laserGameButton);

        laserGameButton.setOnAction(e -> {
            showSubScene(sandboxSubScene);
        });
    }

    private void createReturnButton() {
        LaserGameButtons returnButton = new LaserGameButtons("Return");
        addMenuButton(returnButton);

        returnButton.setOnAction(e -> {
            this.primaryStage.getScene().setRoot(new SceneStartPane(primaryStage, new SceneStartController()).getAnchorPaneRoot());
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

    private InfoLabel createHeaderLabel() {
        InfoLabel headerLabel = new InfoLabel("Choose a Game Mode");

        headerLabel.setAlignment(Pos.CENTER);
        headerLabel.setLabelFont(80);
        GridPane.setHalignment(headerLabel, Pos.CENTER.getHpos());

        return headerLabel;
    }

    private VBox createLevelButtons() {
        VBox levelButtons = new VBox(10);
        levelButtons.setAlignment(Pos.CENTER_LEFT);
        levelButtons.setPrefWidth(70);

        for (int i = 1; i <= PredefinedLevels.getPredefinedLevels().size(); i++) {
            LaserGameButtons levelButton = createLevelButton(i);
            levelButtons.getChildren().add(levelButton);
        }
        return levelButtons;
    }

    private VBox createSandboxLevelButtons() {
        VBox sandboxLevelButtons = new VBox(10);
        sandboxLevelButtons.setAlignment(Pos.CENTER);
        sandboxLevelButtons.setPrefWidth(70);

        for (int i = 1; i <= PredefinedSandboxLevels.getPredefinedSandboxLevels().size(); i++) {
            LaserGameButtons sandboxLevelButton = createSandboxLevelButton(i);
            sandboxLevelButtons.getChildren().add(sandboxLevelButton);
        }
        return sandboxLevelButtons;
    }

    private VBox createBonusLevelButtons() {
        VBox bonusLevelButtons = new VBox(10);
        bonusLevelButtons.setAlignment(Pos.CENTER_RIGHT);
        bonusLevelButtons.setPrefWidth(70);

        for (int i = -1; i >= -PredefinedBonusLevels.getPredefinedBonusLevels().size(); i--) {
            LaserGameButtons bonusLevelButton = createBonusLevelButton(i);
            bonusLevelButtons.getChildren().add(bonusLevelButton);
        }
        return bonusLevelButtons;
    }

    private LaserGameButtons createLevelButton(int levelNumber) {
        LaserGameButtons levelButton = new LaserGameButtons("Level " + levelNumber);
        levelButton.setOnMouseClicked(event -> {
            Level level = PredefinedLevels.getPredefinedLevels().get(levelNumber - 1);
            controller.getGameEngine().setLevel(level);
            controller.getGameEngine().setGameMode(GameModes.SpecificLevelMode);
            ScenePlayGame scenePlayGame = new StandardBoardUI(primaryStage, new ScenePlayGameController(controller.getGameEngine(), LoadEnum.NEW));
            primaryStage.setScene(scenePlayGame.getScenePlayGame());
        });
        return levelButton;
    }

    private LaserGameButtons createBonusLevelButton(int levelNumber) {
        LaserGameButtons bonusLevelButton = new LaserGameButtons("Level " + levelNumber);
        bonusLevelButton.setOnMouseClicked(event -> {
            Level level = PredefinedBonusLevels.getLevel(levelNumber);
            controller.getGameEngine().setLevel(level);
            ScenePlayGame scenePlayGame = new StandardBoardUI(primaryStage, new ScenePlayGameController(controller.getGameEngine(), LoadEnum.NEW));
            primaryStage.setScene(scenePlayGame.getScenePlayGame());
        });
        return bonusLevelButton;
    }

    private LaserGameButtons createSandboxLevelButton(int levelNumber) {
        LaserGameButtons sandBoxLevelButton = new LaserGameButtons("Level " + levelNumber);
        sandBoxLevelButton.setOnMouseClicked(event -> {
            Level level = PredefinedSandboxLevels.getPredefinedSandboxLevels().get(levelNumber - 1);
            controller.getGameEngine().setLevel(level);
            controller.getGameEngine().setGameMode(GameModes.SandboxMode);
            SandboxBoardUI sandboxBoardUI = new SandboxBoardUI(primaryStage, new ScenePlayGameController(controller.getGameEngine(), false));
            primaryStage.setScene(sandboxBoardUI.getScenePlayGame());
        });
        return sandBoxLevelButton;
    }


    private ScrollPane createScrollPane(VBox content) {
        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        return scrollPane;
    }


    private LaserGameComboBoxes<Campaign> createCampaignComboBox() {
        LaserGameComboBoxes<Campaign> campaignComboBox = new LaserGameComboBoxes<Campaign>("Campaign");
        List<Campaign> predefinedCampaigns = PredefinedCampaigns.getPredefinedCampaigns();
        campaignComboBox.setItems(FXCollections.observableArrayList(predefinedCampaigns));
        campaignComboBox.setPromptText("CAMPAIGN");

        campaignComboBox.setOnAction(event -> {
            Campaign selectedCampaign = campaignComboBox.getTypedValue();
            controller.getGameEngine().selectGameMode(GameModes.CampaignMode, selectedCampaign);
            ScenePlayGame scenePlayGame = new StandardBoardUI(primaryStage, new ScenePlayGameController(controller.getGameEngine(), LoadEnum.NEW));
            primaryStage.setScene(scenePlayGame.getScenePlayGame());
        });
        return campaignComboBox;
    }

    private LaserGameComboBoxes<Difficulty> createRandomComboBox() {
        LaserGameComboBoxes<Difficulty> difficultyRandomComboBox = new LaserGameComboBoxes<Difficulty>("Random");
        difficultyRandomComboBox.setItems(FXCollections.observableArrayList(Difficulty.values()));
        difficultyRandomComboBox.setPromptText("RANDOM");

        difficultyRandomComboBox.setOnAction(event -> {
            Difficulty selectedDifficulty = difficultyRandomComboBox.getTypedValue();
            controller.getGameEngine().selectGameMode(GameModes.RandomLevelMode, selectedDifficulty);
            ScenePlayGame scenePlayGame = new StandardBoardUI(primaryStage, new ScenePlayGameController(controller.getGameEngine(), LoadEnum.NEW));
            primaryStage.setScene(scenePlayGame.getScenePlayGame());
        });
        return difficultyRandomComboBox;
    }
    @Override
    public void update(Game state) {
        players = state.getPlayers();

        createListOfPlayersJoined();
        if (state.getStatus() == GameStatus.RUNNING) {


            Platform.runLater(() -> {
                controller.getGameEngine().setLevel(PredefinedLevels.getLevel(state.getIdOfLevelToBePlayer()));

                ScenePlayGame scenePlayGame = new StandardBoardUI(primaryStage, new ScenePlayGameController(controller.getGameEngine(), LoadEnum.NEW, true));
                scenePlayGame.setPlayer(player);
                primaryStage.setScene(scenePlayGame.getScenePlayGame());

            });
        }

        if (state.getStatus() == GameStatus.ENDED) {

            Platform.runLater(() -> {

                WinnerLoserAlert multiplayerAlerts = new WinnerLoserAlert(Alert.AlertType.INFORMATION);

                if (player.getName().equals(state.getWinner().getName())) {
                    multiplayerAlerts.winnerAlert(state.getWinner().getName());
                    this.primaryStage.getScene().setRoot(new SceneStartPane(primaryStage, new SceneStartController()).getAnchorPaneRoot());
                    onlineGameController.stop();
                } else {
                    multiplayerAlerts.loserAlert(state.getWinner().getName());
                    this.primaryStage.getScene().setRoot(new SceneStartPane(primaryStage, new SceneStartController()).getAnchorPaneRoot());
                    onlineGameController.stop();
                }

            });
        }

    }

}

