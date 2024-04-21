package View.Views;

import View.Controllers.LaserGameButtons;
import View.Controllers.LaserMazeSubScenes;
import View.Controllers.SceneLevelChooseController;
import View.Controllers.TextForSubScenes;
import javafx.scene.control.Label;
import javafx.scene.effect.Effect;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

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


    public SceneStartPane(Stage primarystage) {
        this.primarystage = primarystage;
        buttons = new ArrayList<>();
        anchorPaneRoot = new AnchorPane();


        createSubsScenes();
        createHeaderLabel();
        createButtons();

    }

    private void createSubsScenes() {
        creditsSubScene = new LaserMazeSubScenes();
        TextForSubScenes creditsText = new TextForSubScenes("Goblin Laser Maze was created by: \n" +
                "Mathias Markvardsen (s225182) \n" +
                "Mikkel Tokkesdal (s225181) \n" +
                "Linus Juni (s225181) \n" +
                "Felipe Bahamondes (s225181) \n" +
                "Caspar Sonne (s225181) \n" +
                "Oscar Wohlfarht (s225181) \n");
        creditsSubScene.getPaneChildren().add(creditsText.getLabel());

        scoresSubscene = new LaserMazeSubScenes();
        loadGameSubScene = new LaserMazeSubScenes();
        helpSubScene = new LaserMazeSubScenes();
        anchorPaneRoot.getChildren().addAll(creditsSubScene, scoresSubscene, loadGameSubScene, helpSubScene);
    }

    public void showSubScene(LaserMazeSubScenes subScene) {
        if (subSceneToHide != null) {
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

    private void createHelpButton() {
        LaserGameButtons helpButton = new LaserGameButtons("Help");
        addMenuButton(helpButton);

        helpButton.setOnAction(event -> {
            showSubScene(helpSubScene);
        });
    }

    private void createNewButton() {
        LaserGameButtons newGameButton = new LaserGameButtons("New Game");
        addMenuButton(newGameButton);

        newGameButton.setOnMouseClicked(event -> {
            SceneLevelChoose sceneLevel = new SceneLevelChoose(primarystage, new SceneLevelChooseController());
            primarystage.setScene(sceneLevel.getLevelScene());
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
}

