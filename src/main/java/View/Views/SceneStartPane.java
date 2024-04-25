package View.Views;

import View.Controllers.*;
import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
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


    public SceneStartPane(Stage primarystage) {
        this.primarystage = primarystage;
        buttons = new ArrayList<>();
        anchorPaneRoot = new AnchorPane();

        createBackground(anchorPaneRoot);
        createButtons();
        createSubScenes();
        createHeaderLabel();

    }

    private void createSubScenes() {

        scoresSubscene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().add(scoresSubscene);

        helpSubScene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().add(helpSubScene);

        creditsSubScene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().add(creditsSubScene);

        createNewGameSubScene();
        createLoadGameSubScene();

    }

    private void createNewGameSubScene() {
        newGameSubScene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().add(newGameSubScene);

        InfoLabel userNameLabel = new InfoLabel("Write Your Username");
        System.out.println(userNameLabel.getText());
        userNameLabel.setLayoutX(110);
        userNameLabel.setLayoutY(25);
        userNameLabel.setLabelFont(35);
        newGameSubScene.getPane().getChildren().add(userNameLabel);


        defineUsername defineUsername = new defineUsername();
        defineUsername.setLayoutX(100);
        defineUsername.setLayoutY(200);

        LaserGameButtons StartGameButton = createStartGameButton();
        defineUsername.getPane().getChildren().add(StartGameButton);
        newGameSubScene.getPane().getChildren().add(defineUsername);

    }

    private void createLoadGameSubScene() {
        loadGameSubScene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().add(loadGameSubScene);

        InfoLabel loadGameLabel = new InfoLabel("Select a level to load");
        System.out.println(loadGameLabel.getText());
        loadGameLabel.setLayoutX(110);
        loadGameLabel.setLayoutY(25);
        loadGameLabel.setLabelFont(35);
        loadGameSubScene.getPane().getChildren().add(loadGameLabel);
    }

    private LaserGameButtons createStartGameButton() {
        LaserGameButtons startButton = new LaserGameButtons("Start Game");

        startButton.setOnAction(e -> {
            SceneLevelChoosePane sceneLevel = new SceneLevelChoosePane(primarystage, new SceneLevelChooseController());
            primarystage.getScene().setRoot(sceneLevel);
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

