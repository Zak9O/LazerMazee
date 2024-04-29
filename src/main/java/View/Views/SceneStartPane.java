package View.Views;

import Main.Models.Player;
import Main.SaveStatusCodes;
import View.Controllers.*;
import javafx.animation.Interpolator;
import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.scene.effect.Effect;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;
import javafx.util.Duration;

import Main.Point;

import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

public class SceneStartPane extends AnchorPane {

    private static final int MENU_BUTTOM_START_X = 50;
    private static final int MENU_BUTTOM_START_Y = 200;
    private Stage primarystage;

    private List<LaserGameButtons> buttons;

    private AnchorPane anchorPaneRoot;

    private LaserMazeSubScenes creditsSubScene;
    private LaserMazeSubScenes scoresSubscene;
    private LaserMazeSubScenes loadGameSubScene;
    private LaserMazeSubScenes helpSubScene;

    private LaserMazeSubScenes subSceneToHide;
    private LaserMazeSubScenes newGameSubScene;

    private DefineUsername defineUsername;
    private SceneStartController controller;




    public SceneStartPane(Stage primarystage, SceneStartController controller) {


        this.primarystage = primarystage;
        this.controller = controller;
        buttons = new ArrayList<>();
        anchorPaneRoot = new AnchorPane();

        //createBackground(anchorPaneRoot);
        CustomBackgrounds.createGoblinBackground(anchorPaneRoot);

        createButtons();
        createSubsScenes();
        createHeaderLabel();
    }

    private void createSubsScenes() {

        scoresSubscene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().add(scoresSubscene);

        createHelpSubScene();

        createCreditsSubscene();

        createNewGameSubScene();
        createLoadGameSubScene();

    }

    private void createCreditsSubscene() {
        creditsSubScene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().add(creditsSubScene);

        InfoLabel creditsLabel = new InfoLabel("CREDITS");
        creditsLabel.setLayoutX(100);
        creditsLabel.setLayoutY(25);
        creditsLabel.setLabelFont(35);
        creditsLabel.setBackGroundForLabel();
        creditsSubScene.getPane().getChildren().add(creditsLabel);

        TextFlow creditsText = new TextFlow();

        Hyperlink repo = new Hyperlink("https://gitlab.gbar.dtu.dk/02160-f24/group-15");
        repo.setOnAction(actionEvent -> {
            try {
                Desktop.getDesktop().browse(new URI("https://gitlab.gbar.dtu.dk/02160-f24/group-15"));
            } catch (IOException | URISyntaxException e) {
                throw new RuntimeException(e);
            }
        });

        TextForSubScene introCreditsText = new TextForSubScene(
                "Goblin Laser Maze was created by: \n" +
                        "Morten (s225181) a.k.a MorLester \n" +
                        "Casper (s225169) a.k.a Casperges\n" +
                        "Linus (225224) a.k.a Torvald's protegee or something like that\n" +
                        "Mathias (s225182) a.k.a Autismo \n" +
                        "Oscar (s225117) a.k.a Mr. refugee \n" +
                        "Felipe (s221516) a.k.a Child Slayer\n" +
                        "We are never looking back on this project \n\n" +
                        "If you need more help understanding danish spaghetti, visit this link:\n");

        creditsText.getChildren().add(introCreditsText);
        creditsText.getChildren().add(repo);

        creditsText.setLayoutX(50);
        creditsText.setLayoutY(100);
        creditsSubScene.getPane().getChildren().add(creditsText);


    }

    private void createHelpSubScene() {
        helpSubScene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().add(helpSubScene);

        InfoLabel helpLabel = new InfoLabel("Here's some help!");
        helpLabel.setLayoutX(100);
        helpLabel.setLayoutY(25);
        helpLabel.setLabelFont(35);
        helpLabel.setBackGroundForLabel();
        helpSubScene.getPane().getChildren().add(helpLabel);

        TextFlow helpText = new TextFlow();

        Hyperlink laserMazeRules = new Hyperlink("https://kortlink.dk/goblinLaserMaze/2q2p3");
        laserMazeRules.setOnAction(actionEvent -> {
            try {
                Desktop.getDesktop().browse(new URI("https://kortlink.dk/goblinLaserMaze/2q2p3"));
            } catch (IOException | URISyntaxException e) {
                throw new RuntimeException(e);
            }
        });

        TextForSubScene introHelpText = new TextForSubScene(
                "Hey there! Welcome to Laser Maze, goblin friend!\n" +
                "Ready to guide the shiny light to its target?\n" +
                "Use your inventory pieces to bounce that laser beam around.\n" +
                "Click on them to spin 'em any way you want. Need to take a piece\n" +
                "out? Just click the button to send it back to the goblin stash.\n" +
                "Now go on, get that laser where it needs to be!\n" +
                "May your aim be as true as a goblin's nose for treasure.\n" +
                "Good luck!\n\n" +
                "If you need more help, visit this link:\n");

        helpText.getChildren().add(introHelpText);
        helpText.getChildren().add(laserMazeRules);

        helpText.setLayoutX(50);
        helpText.setLayoutY(100);
        helpSubScene.getPane().getChildren().add(helpText);

    }

    private void createNewGameSubScene() {
        newGameSubScene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().add(newGameSubScene);

        InfoLabel userNameLabel = new InfoLabel("Write Your Username");
        System.out.println(userNameLabel.getText());
        userNameLabel.setLayoutX(110);
        userNameLabel.setLayoutY(25);
        userNameLabel.setLabelFont(35);
        userNameLabel.setBackGroundForLabel();
        newGameSubScene.getPane().getChildren().add(userNameLabel);


        defineUsername = new DefineUsername();
        defineUsername.setLayoutX(140);
        defineUsername.setLayoutY(150);
        // defineUsername.maxWidthProperty().bind(newGameSubScene.widthProperty().subtract(200));


        newGameSubScene.getPane().getChildren().add(defineUsername);

        LaserGameButtons StartGameButton = createStartGameButton();
        StartGameButton.setLayoutX(200);
        StartGameButton.setLayoutY(300);

        newGameSubScene.getPane().getChildren().add(StartGameButton);

    }

    private void createLoadGameSubScene() {
        loadGameSubScene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().add(loadGameSubScene);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        LaserGameButtons loadCam1 = new LaserGameButtons("Slot 1");
        loadCam1.setOnAction(event ->{
            SaveStatusCodes loadVar = controller.getGameEngine().loadData("Slot1");
            if (controller.checkLoadStatus(loadVar)) {
                this.primarystage.setScene(new ScenePlayGameStandard(primarystage, new ScenePlayGameStandardController(controller.getGameEngine(), LoadEnum.LOADING)).getScenePlayGame());
            } else {
                alert.setTitle("Load Error");
                alert.setContentText("No data loaded to this slot yet!");
                alert.showAndWait();
            }
        });

        loadCam1.setLayoutX(50);
        loadCam1.setLayoutY(100);

        LaserGameButtons loadCam2 = new LaserGameButtons("Slot 2");
        loadCam2.setOnAction(event ->{
            SaveStatusCodes loadVar = controller.getGameEngine().loadData("Slot2");
            if (controller.checkLoadStatus(loadVar)) {
                this.primarystage.setScene(new ScenePlayGameStandard(primarystage, new ScenePlayGameStandardController(controller.getGameEngine(), LoadEnum.LOADING)).getScenePlayGame());
            } else {
                alert.setTitle("Load Error");
                alert.setContentText("No data loaded to this slot yet!");
                alert.showAndWait();
            }
        });

        loadCam2.setLayoutX(300);
        loadCam2.setLayoutY(100);

        LaserGameButtons loadLev1 = new LaserGameButtons("Slot 3");
        loadLev1.setOnAction(event ->{
            SaveStatusCodes loadVar = controller.getGameEngine().loadData("Slot3");
            if (controller.checkLoadStatus(loadVar)) {
                this.primarystage.setScene(new ScenePlayGameStandard(primarystage, new ScenePlayGameStandardController(controller.getGameEngine(), LoadEnum.LOADING)).getScenePlayGame());
            } else {
                alert.setTitle("Load Error");
                alert.setContentText("No data loaded to this slot yet!");
                alert.showAndWait();
            }
        });

        loadLev1.setLayoutX(50);
        loadLev1.setLayoutY(300);

        LaserGameButtons loadLev2 = new LaserGameButtons("Slot 4");
        loadLev2.setOnAction(event ->{
            SaveStatusCodes loadVar = controller.getGameEngine().loadData("Slot4");
            if (controller.checkLoadStatus(loadVar)) {
                this.primarystage.setScene(new ScenePlayGameStandard(primarystage, new ScenePlayGameStandardController(controller.getGameEngine(), LoadEnum.LOADING)).getScenePlayGame());
            } else {
                alert.setTitle("Load Error");
                alert.setContentText("No data loaded to this slot yet!");
                alert.showAndWait();
            }
        });

        loadLev2.setLayoutX(300);
        loadLev2.setLayoutY(300);

        InfoLabel loadGameLabel = new InfoLabel("Select a save to load");
        loadGameLabel.setLayoutX(110);
        loadGameLabel.setLayoutY(25);
        loadGameLabel.setLabelFont(35);
        loadGameLabel.setBackGroundForLabel();

        loadGameSubScene.getPane().getChildren().addAll(loadGameLabel, loadCam1, loadCam2, loadLev1, loadLev2);
    }

    private LaserGameButtons createStartGameButton() {
        LaserGameButtons startButton = new LaserGameButtons("Start Game");

        startButton.setOnAction(e -> {
            LevelChoosePane sceneLevel = new LevelChoosePane(primarystage, new SceneLevelChooseController(controller.getGameEngine()), defineUsername.getUsernameField().getText());

            if (defineUsername.getUsernameField().getText().isEmpty()) {
                Alert usernameAlert = new Alert(Alert.AlertType.ERROR);
                usernameAlert.setHeaderText("No username found");
                usernameAlert.setContentText("Please enter a valid username before proceeding.");
                usernameAlert.showAndWait();
            }
            else {


                Player p = new Player(defineUsername.getUsernameField().getText());

                sceneLevel.setPlayer(p);
                primarystage.getScene().setRoot(sceneLevel);
            }
        });

        return startButton;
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
        anchorPaneRoot.getChildren().add(button);
    }

    private void createButtons() {
        createNewButton();
        createLoadGame();
        createScoresButton();
        createHelpButton();
        createCreditsButton();
        createExitButton();

    }



    private void createNewButton() {
        LaserGameButtons newGameButton = new LaserGameButtons("New Game");
        addMenuButton(newGameButton);

        newGameButton.setOnMouseClicked(event -> {
            showSubScene(newGameSubScene);
        });

    }

    private void createLoadGame() {
        LaserGameButtons loadGameButton = new LaserGameButtons("Load Game");
        addMenuButton(loadGameButton);

        loadGameButton.setOnMouseClicked(event -> {
            showSubScene(loadGameSubScene);
        });
    }

    private void createExitButton() {
        LaserGameButtons exitButton = new LaserGameButtons("Exit");
        addMenuButton(exitButton);
        exitButton.setOnMouseClicked(event -> {
            primarystage.close();
        });
    }

    private void createHelpButton() {
        LaserGameButtons helpButton = new LaserGameButtons("Help");
        addMenuButton(helpButton);

        helpButton.setOnAction(event -> {
            showSubScene(helpSubScene);
        });
    }

    private void createCreditsButton() {
        LaserGameButtons creditsButton = new LaserGameButtons("Credits");
        addMenuButton(creditsButton);

        creditsButton.setOnAction(event -> {
            showSubScene(creditsSubScene);
        });

    }

    private void createScoresButton() {
        LaserGameButtons scoresButton = new LaserGameButtons("Scores");
        addMenuButton(scoresButton);

        scoresButton.setOnAction(event -> {
            showSubScene(scoresSubscene);
        });
    }


    private void createHeaderLabel() {
        Label headerLabel = new Label("LASER GAME");
        headerLabel.getStyleClass().add("label-heading");
        headerLabel.getStylesheets().add(getClass().getResource("/HeaderLabel.css").toExternalForm());
        headerLabel.getStyleClass().add("label-header");
        AnchorPane.setTopAnchor(headerLabel, 10.0);
        AnchorPane.setLeftAnchor(headerLabel, 0.0);
        AnchorPane.setRightAnchor(headerLabel, 0.0);

        anchorPaneRoot.getChildren().add(headerLabel);

    }

    public AnchorPane getAnchorPaneRoot() {
        return anchorPaneRoot;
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

