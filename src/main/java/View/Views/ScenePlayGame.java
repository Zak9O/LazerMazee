package View.Views;

import Main.Board;
import Main.Campaign.Campaign;
import Main.GameModeResult;
import Main.GameModeStatusCode;
import Main.Pieces.*;
import Main.Verifier.Laser;
import Main.Verifier.LaserFragment;
import View.Controllers.*;
import Main.Verifier.VerificationResult;
import View.Controllers.*;
import javafx.animation.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.image.ImageView;

import java.io.File;
import java.util.List;
import java.util.Optional;

public class ScenePlayGame {
    protected Stage primaryStage;
    protected Scene scenePlayGame;
    protected StackPane laserGameBoard;
    protected StackPane laserGameSandbox;
    protected ScenePlayGameStandardController controller;
    protected final static int width = 1000;
    protected final static int height = 800;
    private Laser laser;
    private Canvas laserCanvas;

    public ScenePlayGame(Stage primaryStage, ScenePlayGameStandardController controller) {
        this.primaryStage = primaryStage;
        this.controller = controller;
        this.laserGameBoard = new StackPane();
        this.laserGameSandbox = new StackPane();

        scenePlayGame = createScenePlayGame();
        controller.setOriginalPiecesOnBoard(controller.getGameEngine().getLevel().getInitialBoard().getPiecesOnBoard());
    }

    protected Scene createScenePlayGame() {

        // Create the BorderPane and add it to the AnchorPane
        BorderPane root = new BorderPane();

        // Create the AnchorPane and set it as the root of the Scene
        scenePlayGame = new Scene(root, width, height);
        primaryStage.setScene(scenePlayGame);

        root.setOnMouseClicked(event -> removeLaser());

        HBox cards = bottomPane();
        HBox info = topPane();
        VBox actions = rightPane();

        root.setTop(info);
        root.setCenter(laserGameBoard);
        root.setBottom(cards);
        root.setRight(actions);

        root.setBackground(createBackground("backgrounds/nightMountains.png"));
        configureSizeOfWindow();

        primaryStage.show();

        return scenePlayGame;
    }
    protected void removeLaser() {
        if (laserCanvas != null) {
            laserGameBoard.getChildren().remove(laserCanvas);
        }
        laserCanvas = null;
    }

    protected void configureSizeOfWindow() {
        laserGameBoard.setMaxHeight(400);
        laserGameBoard.setMaxWidth(400);
        primaryStage.setMinWidth(width);
        primaryStage.setMinHeight(height);
    }


    public void setBorderForRotatablePiece(ImageView imageView) {
        DropShadow borderEffect = new DropShadow();
        borderEffect.setColor(Color.BLUE);
        borderEffect.setWidth(30);
        borderEffect.setHeight(30);
        imageView.setEffect(borderEffect);
    }

    protected HBox topPane() {
        HBox hb = new HBox();

        Button backButton = createReturnButton();
        backButton.setMinWidth(70); // Set the minimum width of the button

        Label levelLabel = createLevelInfo();

        Label targetsToBeHitLabel = createTargetsInfo();

        Label elapsedTimeLabel = createTimer();

        hb.setAlignment(Pos.CENTER);
        hb.getChildren().addAll(backButton, levelLabel, targetsToBeHitLabel, elapsedTimeLabel);
        hb.setSpacing(30); // Increase the spacing between the elements
        hb.setPadding(new Insets(20, 20, 20, 20)); // Increase the padding around the edges
        Color originalColor = Color.LIGHTGRAY;
        double opacity = 0.5; // Set your desired opacity here, between 0.0 (transparent) and 1.0 (opaque)
        Color colorWithOpacity = originalColor.deriveColor(0, 1, 1, opacity);
        hb.setBackground(new Background(new BackgroundFill(colorWithOpacity, new CornerRadii(10), new Insets(10, 10, 10, 10))));

        return hb;
    }
    protected InfoLabel createTargetsInfo() {
        int targetsToBeHitNum = controller.getGameEngine().getLevel().getTargetsToHit();
        String targetsString = "Targets to hit: " + targetsToBeHitNum;
        InfoLabel targetsToBeHitLabel = new InfoLabel(targetsString);
        targetsToBeHitLabel.setLabelFont(40);

        return targetsToBeHitLabel;
    }

    protected static InfoLabel createTimer() {
        long startTime = System.nanoTime();
        InfoLabel elapsedTimeLabel = new InfoLabel("", Color.BLACK, 190, 49);
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double elapsedTimeSeconds = (now - startTime) / 1000000000.0;
                elapsedTimeLabel.setText(String.format("%.2f seconds", elapsedTimeSeconds));
                if (elapsedTimeSeconds > 60) {
                    elapsedTimeLabel.setTextFill(Color.RED);
                }
            }
        };
        timer.start();


        return elapsedTimeLabel;
    }

    protected InfoLabel createLevelInfo() {
        int levelNum = controller.getGameEngine().getLevel().getId();
        String levelString = "LEVEL " + levelNum;
        InfoLabel levelLabel = new InfoLabel(levelString, Color.BLACK);
        levelLabel.setLabelFont(45);
        return levelLabel;
    }

    protected LaserGameButtons createReturnButton() {
        LaserGameButtons backButton = new LaserGameButtons();
        backButton.setOnAction(event -> {
            controller.resetBoard(laserGameBoard);
            LevelChoosePane sceneLevelChoose = new LevelChoosePane(primaryStage, new SceneLevelChooseController(controller.getGameEngine()));
            primaryStage.getScene().setRoot(sceneLevelChoose);
        });
        return backButton;
    }

    protected HBox bottomPane() {
        HBox inventory = new HBox();
        double maxHeight = 75.0;
        double maxWidth = 75.0;

        for (int i = 0; i < controller.getGameEngine().getInventory().size(); i++) {
            Piece piece = controller.getGameEngine().getInventory().get(i);
            if (piece != null) {
                ImageView imageView = new ImageView(classToPNGPiecesFactory.pieceClassToPNG(piece.getClass()));

                imageView.setFitHeight(maxHeight);
                imageView.setFitWidth(maxWidth);

                int finalI = i;
                imageView.setOnDragDetected(event -> {
                    controller.pieceMoveFromInventory(imageView, event, finalI);
                });

                inventory.getChildren().add(imageView);
            }
        }

        inventory.setAlignment(Pos.CENTER);
        BorderPane.setMargin(inventory, new Insets(10, 0, 10, 0));
        return inventory;
    }

    protected VBox rightPane() {
        VBox actions = new VBox();

        ComboBox saveGameButton = saveGame();
        VBox.setMargin(saveGameButton, new Insets(20));

        Button returnToInventory = returnPiecesToInventory();

        Button shootLaser = getShootLaser();
        VBox.setMargin(saveGameButton, new Insets(20));

        InfoLabel currentLivesLabel = currentLivesIfCampaignMode();
        VBox.setMargin(saveGameButton, new Insets(20));

        actions.setAlignment(Pos.CENTER);
        actions.getChildren().addAll(saveGameButton, returnToInventory, shootLaser, currentLivesLabel);

        BorderPane.setMargin(actions, new Insets(0, 10, 0, 0));

        actions.getChildren().addAll(returnToInventory, shootLaser, currentLivesLabel);
        return actions;
    }
    protected ComboBox saveGame() {
        ObservableList<String> options =
                FXCollections.observableArrayList(
                        "Campaign 1",
                        "Campaign 2",
                        "Random 3",
                        "Random 4"
                );

        final ComboBox saves = new ComboBox<>(options);

        saves.setOnAction(event -> {
            String selectedSave = (String) saves.getValue();
            if (selectedSave != null) {
                switch (selectedSave) {
                    case "Campaign 1":
                        controller.getGameEngine().setConfiguration(controller.getBoard());
                        controller.getGameEngine().saveData("Load 1");
                        break;
                    case "Campaign 2":
                        controller.getGameEngine().setConfiguration(controller.getBoard());
                        controller.getGameEngine().saveData("Load 2");
                        break;
                    case "Random 2":
                        controller.getGameEngine().setConfiguration(controller.getBoard());
                        controller.getGameEngine().saveData("LoadR 1");
                        break;
                    case "Random 3":
                        controller.getGameEngine().setConfiguration(controller.getBoard());
                        controller.getGameEngine().saveData("LoadR 2");
                        break;
                    default:
                        break;
                }
            }
        });
        return saves;
    }


    protected InfoLabel currentLivesIfCampaignMode() {
        Campaign campaign = controller.getGameEngine().getCampaign();
        InfoLabel livesLabel = new InfoLabel("");
        if (campaign != null) {
            int currentLives = campaign.getLives();
            livesLabel = new InfoLabel("Lives: " + currentLives, Color.BLACK, 190, 49);
            livesLabel.setLabelFont(40);
            if (currentLives == 1) {
                livesLabel.setTextFill(Color.RED);
            }
            livesLabel.setBackGroundForLabel(190, 49);
            return livesLabel;
        } else {
            InfoLabel emptyLabel = new InfoLabel("");
            return emptyLabel;
        }
    }


    protected LaserGameButtons getShootLaser() {
        LaserGameButtons shootLaser = new LaserGameButtons("Shoot laser!");
        shootLaser.setOnAction(event -> {
            playLaserSound();
            if (laserCanvas != null) {
                laserGameBoard.getChildren().remove(laserCanvas);
            }

            GameModeResult result = controller.shootLaser();
            laser = result.laser;
            GameModeStatusCode gameModeStatusCode = result.statusCode;
            System.out.println(gameModeStatusCode);
            controller.getBoard().getPiecesOnBoard().forEach(piece -> System.out.println(piece.getClass() + " " + controller.getBoard().getOrientationOf(piece)));
            System.out.println(laser);
            drawLaserFragment();
            currentLivesIfCampaignMode();
            actionBasedOnGameModeResult(gameModeStatusCode);
        });

        VBox.setMargin(shootLaser, new Insets(20));
        return shootLaser;
    }

    protected LaserGameButtons returnPiecesToInventory() {
        LaserGameButtons returnToInventory = new LaserGameButtons("Return pieces!");
        returnToInventory.setButtonFont(28);
        returnToInventory.setOnAction(event -> {
            controller.resetBoard(laserGameBoard);

            HBox inventory = bottomPane();
            BorderPane root = (BorderPane) scenePlayGame.getRoot();
            root.setBottom(inventory);
        });
        VBox.setMargin(returnToInventory, new Insets(20));
        return returnToInventory;
    }




    private double gridXToPixels(double x) {
        return (50 + 100 * x);
    }

    private double gridYToPixels(double y) {
        return 500 - (50 + 100 * y);
    }


    private void drawLaserFragment() {
        laserCanvas = new Canvas(500, 500);
        laserCanvas.setOpacity(1);
        laserGameBoard.getChildren().addAll(laserCanvas);
        StackPane.setAlignment(laserCanvas, Pos.TOP_LEFT);
        var ctx = laserCanvas.getGraphicsContext2D();
        ctx.setStroke(Color.RED);
        ctx.setLineWidth(5);

        int step = 1;
        while (true) {
            boolean drawnTo = false;
            for (LaserFragment fragment : laser.getFragments()) {
                int stepStart = fragment.getDrawnAtTimeStep();
                List<Double> trace = fragment.getTrace();
                int index = (step - stepStart) * 2;
                double x0, y0, x1, y1;
                try {
                    x0 = trace.get(index - 2);
                    y0 = trace.get(index - 1);
                    x1 = trace.get(index);
                    y1 = trace.get(index + 1);
                } catch (IndexOutOfBoundsException e) {
                    continue;
                }
                ctx.strokeLine(gridXToPixels(x0), gridYToPixels(y0), gridXToPixels(x1), gridYToPixels(y1));
                drawnTo = true;
            }
            if (!drawnTo) break;
            step++;
            primaryStage.show();
        }
    }


    private void actionBasedOnGameModeResult(GameModeStatusCode gameModeStatusCode) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        Alert alertRandom = new Alert(Alert.AlertType.CONFIRMATION);

        ImageView imageAlertMad = new ImageView("AlertImages/goblin_mad.jpeg");
        ImageView imageAlertSad = new ImageView("AlertImages/goblin_sad.jpeg");
        ImageView imageAlertSmiling = new ImageView("AlertImages/goblin_smiling.jpeg");
        ImageView imageAlertFlex = new ImageView("AlertImages/goblin_flex.jpeg");
        ImageView imageAlertEasterEgg = new ImageView("AlertImages/goblin_easteregg.jpeg");

        scaleAlertImages(imageAlertSmiling, 200, 200);
        scaleAlertImages(imageAlertSad, 200, 200);
        scaleAlertImages(imageAlertMad, 200, 200);
        scaleAlertImages(imageAlertFlex, 200, 200);
        scaleAlertImages(imageAlertEasterEgg, 200, 200);

        setAlertText(alert, gameModeStatusCode);
        setAlertText(alertRandom, gameModeStatusCode);

        String okAlertMessage = "Press OK to return to the main menu";
        String okAndCancelAlertMessage = "Prees OK to return to the main menu. Press Cancel to try again.";

        if (gameModeStatusCode == GameModeStatusCode.CampaignModeFailed) {
            alert.setContentText("Goblin zap! The campaign is over, but not for long! Time to reconfigure those mirrors and give it another shot! " + okAlertMessage);
            alert.setGraphic(imageAlertSad);
            alert.showAndWait();
            this.primaryStage.getScene().setRoot(new SceneStartPane(primaryStage).getAnchorPaneRoot());
        }

        else if (gameModeStatusCode == GameModeStatusCode.RandomLevelFailed) {
            alertRandom.setContentText("Goblin oops! The laser missed its mark. Maybe the mirrors were playing tricks? Don't worry, goblins always find a way! " + okAndCancelAlertMessage);
            alertRandom.setGraphic(imageAlertSad);
            this.primaryStage.getScene().setRoot(new SceneStartPane(primaryStage, new SceneStartController()).getAnchorPaneRoot());
        } else if (gameModeStatusCode == GameModeStatusCode.RandomLevelFailed) {
            alertRandom.setTitle("Game Over");
            alertRandom.setHeaderText("Random Level Failed");
            alertRandom.setContentText("You have lost the game. Click OK to return to the main menu or CANCEL to retry.");

            Optional<ButtonType> result = alertRandom.showAndWait();
            ButtonType button = result.orElse(ButtonType.CLOSE);

            if (button == ButtonType.OK) {
                this.primaryStage.getScene().setRoot(new SceneStartPane(primaryStage, new SceneStartController()).getAnchorPaneRoot());
            } else {
                controller.resetBoard(laserGameBoard);
                this.primaryStage.setScene(new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(controller.getGameEngine(), LoadEnum.NEW)).getScenePlayGame());
            }
        } else if (gameModeStatusCode == GameModeStatusCode.SpecificLevelFailed) {
            alert.setContentText("You have lost the game. Click OK to return to the main menu or CANCEL to retry.");

        }

        else if (gameModeStatusCode == GameModeStatusCode.SpecificLevelFailed) {
            alert.setContentText("Goblin blunder! The mirrors didn't line up this time. Don't give up! Goblins know a thing or two about reflection! " + okAndCancelAlertMessage);
            alert.setGraphic(imageAlertSad);

            Optional<ButtonType> result = alertRandom.showAndWait();
            ButtonType button = result.orElse(ButtonType.CLOSE);

            if (button == ButtonType.OK) {
                this.primaryStage.getScene().setRoot(new SceneStartPane(primaryStage, new SceneStartController()).getAnchorPaneRoot());
            } else {
                controller.resetBoard(laserGameBoard);
                this.primaryStage.setScene(new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(controller.getGameEngine(), LoadEnum.NEW)).getScenePlayGame());
            }
        } else if (gameModeStatusCode == GameModeStatusCode.RandomLevelCompleted) {
            alert.setTitle("Level Solved");
            alert.setHeaderText("Random Level Solved");
            alert.setContentText("Congratulations! You have solved the level. Click OK to return to the level menu.");

        }

        else if (gameModeStatusCode == GameModeStatusCode.RandomLevelCompleted) {
            alert.setContentText("Goblin gleam! You bounced that laser just right! The target is toast! " + okAlertMessage);
            alert.setGraphic(imageAlertSmiling);
            alert.showAndWait();
            this.primaryStage.getScene().setRoot(new LevelChoosePane(primaryStage, new SceneLevelChooseController(controller.getGameEngine())));
        } else if (gameModeStatusCode == GameModeStatusCode.SpecificLevelCompleted) {
            alert.setTitle("Level Solved");
            alert.setHeaderText("Specific Level Solved");
            alert.setContentText("Congratulations! You have solved the level. Click OK to return to the level menu.");
            this.primaryStage.getScene().setRoot(new LevelChoosePane(primaryStage, new SceneLevelChooseController()));
        }

        else if (gameModeStatusCode == GameModeStatusCode.SpecificLevelCompleted) {
            alert.setContentText("Goblin flash! You nailed that level! The laser bounced just like a goblin with too much goblin juice! " + okAlertMessage);
            alert.setGraphic(imageAlertSmiling);
            alert.showAndWait();
            this.primaryStage.getScene().setRoot(new LevelChoosePane(primaryStage, new SceneLevelChooseController(controller.getGameEngine())));
        } else if (gameModeStatusCode == GameModeStatusCode.CampaignLevelSolved) {
            alert.setTitle("Level Solved");
            alert.setHeaderText("Campaign Level Solved");
            alert.setContentText("Congratulations! You have solved the level. Click OK to go to the next level.");
            this.primaryStage.getScene().setRoot(new LevelChoosePane(primaryStage, new SceneLevelChooseController()));
        }

        else if (gameModeStatusCode == GameModeStatusCode.CampaignLevelSolved) {
            alert.setContentText("Goblin shine! You aligned the mirrors perfectly! The laser hit its target! Goblins always find the perfect angle! Press OK to go to your next goblin adventure!");
            alert.setGraphic(imageAlertFlex);
            alert.showAndWait();
            this.primaryStage.setScene(new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(controller.getGameEngine(),LoadEnum.NEW)).getScenePlayGame());
        } else if (gameModeStatusCode == GameModeStatusCode.CampaignLevelFailed) {
            alert.setTitle("Level Failed");
            alert.setHeaderText("Campaign Level Failed");
            alert.setContentText("You have the wrong solution, and therefore lost a life. Try Again!");
            this.primaryStage.setScene(new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(controller.getGameEngine())).getScenePlayGame());
        }

        else if (gameModeStatusCode ==  GameModeStatusCode.CampaignLevelFailed) {
            alert.setContentText("Goblin glare! That level was tricky. The laser didn't quite hit the spot. Goblins never back down! You lost a life, ouch. Try again!");
            alert.setGraphic(imageAlertMad);
            alert.showAndWait();
            controller.resetBoard(laserGameBoard);
            this.primaryStage.setScene(new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(controller.getGameEngine(), LoadEnum.NEW)).getScenePlayGame());
        } else if (gameModeStatusCode == GameModeStatusCode.CampaignModeCompleted) {
            alert.setTitle("Campaign Completed!");
            alert.setHeaderText("Campaign Completed!");
            alert.setContentText("Congratulations! You have solved the campaign. Click OK to return to the level menu.");
            this.primaryStage.setScene(new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(controller.getGameEngine())).getScenePlayGame());
        }

        else if (gameModeStatusCode ==  GameModeStatusCode.CampaignModeCompleted){
            alert.setContentText("Goblin triumph! You completed the campaign! All the mirrors in the right place and the laser on point. Goblin party time! " + okAlertMessage);
            alert.setGraphic(imageAlertSmiling);
            alert.showAndWait();
            this.primaryStage.getScene().setRoot(new LevelChoosePane(primaryStage, new SceneLevelChooseController(controller.getGameEngine())));
        } else {
            alert.setTitle("You found an easter egg!");
            alert.setHeaderText("Easter Egg!");
            alert.setContentText("Congratulations! You found an easter egg!!!");
            this.primaryStage.getScene().setRoot(new LevelChoosePane(primaryStage, new SceneLevelChooseController()));
        }

        else {
            alert.setTitle("Easter Egg");
            alert.setContentText("Goblin whoop! You found a sneaky surprise! An easter egg hidden just for goblin eyes! What could it be? Shiny treasures or goblin tricks? Great find!");
            alert.setGraphic(imageAlertEasterEgg);
            alert.showAndWait();
        }

    }

    private void scaleAlertImages(ImageView imageView, double width, double height) {
        imageView.setFitWidth(width); // set the desired width
        imageView.setFitHeight(height); // set the desired height
        imageView.setPreserveRatio(true); // preserve the aspect ratio
    }

    private void setAlertText(Alert alert, GameModeStatusCode gameModeStatusCode) {
        String headerText = "My goblin friend, i must tell you that your solution makes me say:\n\n" + controller.getGameEngine().getVerificationResult().statusCode.toString();
        String title = gameModeStatusCode.toString();

        alert.setHeaderText(headerText);
        alert.setTitle(title);
    }


    public Scene getScenePlayGame() {
        return scenePlayGame;
    }

    public void setScenePlayGame(Scene scenePlayGame) {
        this.scenePlayGame = scenePlayGame;
    }

    private void playLaserSound () {
        AudioClip audio = new AudioClip(
                new File("src/main/Resources/Sounds/laser-sound.mp3").toURI().toString());
        audio.setVolume(1);
        audio.play();
    }

    private Background createBackground(String imageUrl) {
        Image image = new Image(imageUrl);

        // Set the cover parameter to true
        BackgroundSize bSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, false, true);

        BackgroundImage backgroundImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, bSize);
        return new Background(backgroundImage);
    }
}
