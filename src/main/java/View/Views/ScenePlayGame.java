package View.Views;

import Main.Board;
import Main.Campaign.Campaign;
import Main.GameModeResult;
import Main.GameModeStatusCode;
import Main.Pieces.*;
import Main.Verifier.Laser;
import Main.Verifier.LaserFragment;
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
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.image.ImageView;
import java.util.List;
import java.util.Optional;

public class ScenePlayGame {
    protected Stage primaryStage;
    protected Scene scenePlayGame;
    protected StackPane laserGameBoard;
    protected StackPane laserGameSandbox;
    protected ScenePlayGameStandardController controller;
    protected final int width = 1000;
    protected final int height = 800;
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
        scenePlayGame = new Scene(new BorderPane(), width, height);
        primaryStage.setScene(scenePlayGame);
        BorderPane root = (BorderPane) scenePlayGame.getRoot();

        root.setOnMouseClicked(event -> removeLaser());

        HBox cards = bottomPane();
        HBox info = topPane();
        VBox actions = rightPane();

        root.setTop(info);
        root.setCenter(laserGameBoard);
        root.setBottom(cards);
        root.setRight(actions);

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

    protected void checkForDragAndDropFromInventory(int row, int col, Rectangle square, GridPane root) {
        square.setOnDragDropped(event -> {
            controller.pieceDroppedOnSquare(event, row, 4 - col, square, root);
        });

        square.setOnDragOver(event -> {
            if (event.getGestureSource() != null && event.getDragboard().hasImage()) {
                event.acceptTransferModes(TransferMode.MOVE);
            }
            event.consume();
        });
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

        Label levelLabel = createLevelInfo();

        Label targetsToBeHitLabel = createTargetsInfo();

        Label elapsedTimeLabel = createTimer();

        hb.setAlignment(Pos.CENTER);
        hb.getChildren().addAll(backButton, levelLabel, targetsToBeHitLabel, elapsedTimeLabel);
        return hb;
    }

    protected Label createTargetsInfo() {
        int targetsToBeHitNum = controller.getGameEngine().getLevel().getTargetsToHit();
        String targetsString = "Targets to hit: " + targetsToBeHitNum;
        Label targetsToBeHitLabel = new Label(targetsString);
        targetsToBeHitLabel.setStyle("-fx-font-size: 22px");

        HBox.setMargin(targetsToBeHitLabel, new Insets(20));
        return targetsToBeHitLabel;
    }

    protected static Label createTimer() {
        long startTime = System.nanoTime();
        Label elapsedTimeLabel = new Label();
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                double elapsedTimeSeconds = (now - startTime) / 1000000000.0;
                elapsedTimeLabel.setText(String.format("%.2f seconds", elapsedTimeSeconds));
            }

        };
        timer.start();
        HBox.setMargin(elapsedTimeLabel, new Insets(20));
        return elapsedTimeLabel;
    }

    protected Label createLevelInfo() {
        int levelNum = controller.getGameEngine().getLevel().getId();
        String levelString = "Level " + levelNum;
        Label levelLabel = new Label(levelString);
        levelLabel.setStyle("-fx-font-size: 22px");
        HBox.setMargin(levelLabel, new Insets(20));
        return levelLabel;
    }

    protected Button createReturnButton() {
        Button backButton = new Button("Back");
        backButton.setOnAction(event -> {
            controller.resetBoard(laserGameBoard);
            LevelChoosePane sceneLevelChoose = new LevelChoosePane(primaryStage, new SceneLevelChooseController(controller.getGameEngine()));
            primaryStage.getScene().setRoot(sceneLevelChoose);
            // gameState.resetCampaign();
        });
        HBox.setMargin(backButton, new Insets(40));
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
        VBox.setMargin(returnToInventory, new Insets(20));

        Button shootLaser = getShootLaser();
        VBox.setMargin(saveGameButton, new Insets(20));

        InfoLabel currentLivesLabel = currentLivesIfCampaignMode();
        VBox.setMargin(saveGameButton, new Insets(20));

        actions.setAlignment(Pos.CENTER);
        actions.getChildren().addAll(saveGameButton, returnToInventory, shootLaser, currentLivesLabel);

        BorderPane.setMargin(actions, new Insets(0, 10, 0, 0));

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
            livesLabel = new InfoLabel("Lives: " + currentLives);
            return livesLabel;
        } else {
            InfoLabel emptyLabel = new InfoLabel("");
            return emptyLabel;
        }
    }


    protected Button getShootLaser() {
        Button shootLaser = new Button("Shoot laser!");
        shootLaser.setOnAction(event -> {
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

    protected Button returnPiecesToInventory() {
        Button returnToInventory = new Button("Return pieces to Inventory");
        returnToInventory.setOnAction(event -> {
            controller.resetBoard(laserGameBoard);
            HBox inventory = bottomPane();
            BorderPane root = (BorderPane) scenePlayGame.getRoot();
            root.setBottom(inventory);
        });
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

        if (gameModeStatusCode == GameModeStatusCode.CampaignModeFailed) {
            alert.setTitle("Game Over");
            alert.setHeaderText("Campaign Mode Failed");
            alert.setContentText("You have lost the game. Click OK to return to the main menu.");
            alert.showAndWait();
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
            alert.showAndWait();
            this.primaryStage.getScene().setRoot(new LevelChoosePane(primaryStage, new SceneLevelChooseController(controller.getGameEngine())));
        } else if (gameModeStatusCode == GameModeStatusCode.SpecificLevelCompleted) {
            alert.setTitle("Level Solved");
            alert.setHeaderText("Specific Level Solved");
            alert.setContentText("Congratulations! You have solved the level. Click OK to return to the level menu.");
            alert.showAndWait();
            this.primaryStage.getScene().setRoot(new LevelChoosePane(primaryStage, new SceneLevelChooseController(controller.getGameEngine())));
        } else if (gameModeStatusCode == GameModeStatusCode.CampaignLevelSolved) {
            alert.setTitle("Level Solved");
            alert.setHeaderText("Campaign Level Solved");
            alert.setContentText("Congratulations! You have solved the level. Click OK to go to the next level.");
            alert.showAndWait();
            this.primaryStage.setScene(new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(controller.getGameEngine(),LoadEnum.NEW)).getScenePlayGame());
        } else if (gameModeStatusCode == GameModeStatusCode.CampaignLevelFailed) {
            alert.setTitle("Level Failed");
            alert.setHeaderText("Campaign Level Failed");
            alert.setContentText("You have the wrong solution, and therefore lost a life. Try Again!");
            alert.showAndWait();
            controller.resetBoard(laserGameBoard);
            this.primaryStage.setScene(new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(controller.getGameEngine(), LoadEnum.NEW)).getScenePlayGame());
        } else if (gameModeStatusCode == GameModeStatusCode.CampaignModeCompleted) {
            alert.setTitle("Campaign Completed!");
            alert.setHeaderText("Campaign Completed!");
            alert.setContentText("Congratulations! You have solved the campaign. Click OK to return to the level menu.");
            alert.showAndWait();
            this.primaryStage.getScene().setRoot(new LevelChoosePane(primaryStage, new SceneLevelChooseController(controller.getGameEngine())));
        } else {
            alert.setTitle("You found an easter egg!");
            alert.setHeaderText("Easter Egg!");
            alert.setContentText("Congratulations! You found an easter egg!!!");
            alert.showAndWait();
        }
    }


    public Scene getScenePlayGame() {
        return scenePlayGame;
    }
}
