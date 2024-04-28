package View.Views;

import Main.GameEngine;
import Main.Models.Player;
import View.Controllers.*;
import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.Effect;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;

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

        createBackground(anchorPaneRoot);
        createButtons();
        createSubsScenes();
        createHeaderLabel();
    }

    private void createSubsScenes() {

        scoresSubscene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().add(scoresSubscene);


        createHelpSubScene();

        creditsSubScene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().add(creditsSubScene);

        createNewGameSubScene();
        createLoadGameSubScene();

    }

    private void createHelpSubScene() {
        helpSubScene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().add(helpSubScene);

        InfoLabel helpLabel = new InfoLabel("Well Hello There:");
        helpLabel.setLayoutX(100);
        helpLabel.setLayoutY(25);
        helpLabel.setLabelFont(35);
        helpLabel.setBackGroundForLabel();
        helpSubScene.getPane().getChildren().add(helpLabel);

        TextForSubScene textForSubScene = new TextForSubScene(
                "        \"Welcome to Laser Maze! \\n\\n\" +\n" +
                "                \"The goal of the game is to direct the laser beam to the target. \\n\\n\" +\n" +
                "                \"You can use the pieces in the inventory to direct the laser beam. \\n\\n\" +\n" +
                "                \"You can rotate the pieces by clicking on them. \\n\\n\" +\n" +
                "                \"You can also remove the pieces by clicking on the return to inventory button. \\n\\n\" +\n" +
                "                \"Good Luck! \\n\\n\");");
        textForSubScene.setLayoutX(50);
        textForSubScene.setLayoutY(100);
        helpSubScene.getPane().getChildren().add(textForSubScene);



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
        defineUsername.setLayoutX(100);
        defineUsername.setLayoutY(200);

        LaserGameButtons StartGameButton = createStartGameButton();
        defineUsername.getPane().getChildren().add(StartGameButton);
        newGameSubScene.getPane().getChildren().add(defineUsername);


    }

    private void createLoadGameSubScene() {
        loadGameSubScene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().add(loadGameSubScene);

        Button loadCam1 = new Button("Campaign 1");
        loadCam1.setOnAction(event ->{
            controller.getGameEngine().loadData("Load 1");
            this.primarystage.setScene(new ScenePlayGameStandard(primarystage, new ScenePlayGameStandardController(controller.getGameEngine(), LoadEnum.LOADING)).getScenePlayGame());
        });

        Button loadCam2 = new Button("Campaign 2");
        loadCam1.setOnAction(event ->{
            controller.getGameEngine().loadData("Load 2");
            this.primarystage.setScene(new ScenePlayGameStandard(primarystage, new ScenePlayGameStandardController(controller.getGameEngine(), LoadEnum.LOADING)).getScenePlayGame());
        });

        Button loadRandom1 = new Button("Random 1");
        loadCam1.setOnAction(event ->{
            controller.getGameEngine().loadData("LoadR 1");
            this.primarystage.setScene(new ScenePlayGameStandard(primarystage, new ScenePlayGameStandardController(controller.getGameEngine(), LoadEnum.LOADING)).getScenePlayGame());
        });

        Button loadRandom2 = new Button("Random 2");
        loadCam1.setOnAction(event ->{
            controller.getGameEngine().loadData("LoadR 2");
            this.primarystage.setScene(new ScenePlayGameStandard(primarystage, new ScenePlayGameStandardController(controller.getGameEngine(), LoadEnum.LOADING)).getScenePlayGame());
        });


        InfoLabel loadGameLabel = new InfoLabel("Select a level to load");
        loadGameLabel.setLayoutX(110);
        loadGameLabel.setLayoutY(25);
        loadGameLabel.setLabelFont(35);

        loadCam1.setLayoutX(150);
        loadCam1.setLayoutY(150);

        loadGameSubScene.getPane().getChildren().addAll(loadGameLabel, loadCam1, loadCam2, loadRandom1, loadRandom2);
    }

    private LaserGameButtons createStartGameButton() {
        LaserGameButtons startButton = new LaserGameButtons("Start Game");

        startButton.setOnAction(e -> {
            LevelChoosePane sceneLevel = new LevelChoosePane(primarystage, new SceneLevelChooseController(controller.getGameEngine()));

            if (defineUsername.getUsernameField().getText().isEmpty()) {
                System.out.println("Please enter a username");

            }
            else {
                Player player = new Player(defineUsername.getUsernameField().getText());
                sceneLevel.setPlayer(player);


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
        Effect effect = headerLabel.getEffect();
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

