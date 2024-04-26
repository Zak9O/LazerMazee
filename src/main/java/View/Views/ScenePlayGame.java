package View.Views;

import Main.Campaign.Campaign;
import Main.GameModeResult;
import Main.GameModeStatusCode;
import Main.Orientation;
import Main.Pieces.*;
import Main.Verifier.Laser;
import Main.Verifier.LaserFragment;
import Main.Verifier.VerificationResult;
import View.Controllers.InfoLabel;
import View.Controllers.SceneLevelChooseController;
import View.Controllers.ScenePlayGameStandardController;
import View.GameState;
import javafx.animation.*;
import javafx.collections.ObservableList;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.image.ImageView;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

//TODO: Fix so that campaign lives actually shows up and is updated correctly.
//TODO: Fix so that we handle all cases for gameModeStatusCode (see bottom huge if else guy)

public class ScenePlayGame {
    protected Stage primaryStage;
    protected Scene scenePlayGame;
    protected StackPane laserGameBoard;
    protected StackPane laserGameSandbox;
    protected ScenePlayGameStandardController controller;
    protected GameState gameState;
    protected List<Double> laserDraw;
    protected final int height = 800;
    protected final int width = 1000;
    private Laser laser;
    private final List<Canvas> laserCanvases = new ArrayList<>();

    private VBox actions;
    
    protected final int pieceSize = 100;
    public ScenePlayGame(Stage primaryStage, ScenePlayGameStandardController controller) {
        this.primaryStage = primaryStage;
        this.controller = controller;
        this.laserGameBoard = new StackPane();
        this.laserGameSandbox = new StackPane();
        this.actions = new VBox();
        scenePlayGame = createScenePlayGame();
        controller.setOriginalPiecesOnBoard(controller.getBoard().getPiecesOnBoard());
        updateBoard();
    }

    protected Scene createScenePlayGame() {
        scenePlayGame = new Scene(new BorderPane(), width, height);
        primaryStage.setScene(scenePlayGame);
        BorderPane root = (BorderPane) scenePlayGame.getRoot();

        root.setOnMouseClicked(event -> removePolyline());

        HBox cards = bottomPane();
        HBox info = topPane();


        actions = rightPane();

        root.setTop(info);
        root.setCenter(laserGameBoard);
        root.setBottom(cards);
        root.setRight(actions);

        configureSizeOfWindow();

        primaryStage.show();

        return scenePlayGame;
    }

    protected void removePolyline() {
        try {
            laserCanvases.forEach(canvas -> laserGameBoard.getChildren().remove(canvas));
            laserCanvases.clear();
        } catch (Exception e) {
            System.out.println("No laser to remove");
        }
    }

    protected void configureSizeOfWindow() {
        laserGameBoard.setMaxHeight(400);
        laserGameBoard.setMaxWidth(400);
        primaryStage.setMinWidth(width);
        primaryStage.setMinHeight(height);
    }

    protected void updateBoard() {
        int inventoryHeight = 300;
        int actionBarWidth = 50;
        int size = 5;
        double maxWidth = primaryStage.getWidth() - actionBarWidth;
        double maxHeight = primaryStage.getHeight() - inventoryHeight;
        double tileSize = Math.min(maxWidth / size, maxHeight / size);

        for (Node node : laserGameBoard.getChildren()) {
            if (node instanceof Rectangle) {
                Rectangle square = (Rectangle) node;
                square.setWidth(tileSize);
                square.setHeight(tileSize);
            }
        }
    }


    protected static StackPane makeIndicatorForTargetAndMirrorPieces(ImageView imageView) {
        StackPane stackPane = new StackPane();
        Circle redDot = new Circle(10);
        Circle whiteDot = new Circle(5);
        redDot.setFill(Color.RED);
        whiteDot.setFill(Color.WHITE);
        stackPane.getChildren().addAll(imageView, redDot, whiteDot);
        return stackPane;
    }

    public void alignImageView(ImageView imageView) {
        GridPane.setHalignment(imageView, HPos.CENTER);
        GridPane.setValignment(imageView, VPos.CENTER);
    }

    protected void alignStackPane(StackPane stackPane) {
        GridPane.setHalignment(stackPane, HPos.CENTER);
        GridPane.setValignment(stackPane, VPos.CENTER);
    }

    public void fitImagesToSquares(Rectangle square, ImageView imageView) {
        imageView.fitWidthProperty().bind(square.widthProperty().multiply(0.9));
        imageView.fitHeightProperty().bind(square.heightProperty().multiply(0.9));
    }

    public void setBorderForRotatablePiece(ImageView imageView) {
        DropShadow borderEffect = new DropShadow();
        borderEffect.setColor(Color.BLUE);
        borderEffect.setWidth(30);
        borderEffect.setHeight(30);
        imageView.setEffect(borderEffect);
    }

    protected void checkForDragAndDropFromInventory(int row, int col, Rectangle square, GridPane root) {
        square.setOnDragDropped(event -> {
            controller.pieceDroppedOnSquare(event, row, 4-col, square, root);
        });

        square.setOnDragOver(event -> {
            if (event.getGestureSource() != null && event.getDragboard().hasImage()) {
                event.acceptTransferModes(TransferMode.MOVE);
            }
            event.consume();
        });
    }

    protected static void styleOfSquares(Rectangle square) {
        square.setFill(Color.WHITE);
        square.setStroke(Color.LIGHTGRAY);
        square.setStrokeWidth(4);
        square.setEffect(new DropShadow(10, Color.BLACK));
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
            SceneLevelChoosePane sceneLevelChoose = new SceneLevelChoosePane(primaryStage, new SceneLevelChooseController());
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

        for (int i = 0; i < controller.getGameEngine().getLevel().getInventory().size() ; i++) {
            Piece piece = controller.getGameEngine().getLevel().getInventory().get(i);
            ImageView imageView = new ImageView(classToPNGPiecesFactory.pieceClassToPNG(piece.getClass()));

            imageView.setFitHeight(maxHeight);
            imageView.setFitWidth(maxWidth);

            int finalI = i;
            imageView.setOnDragDetected(event -> {
                controller.pieceMoveFromInventory(imageView, event, finalI);
            });

            inventory.getChildren().add(imageView);
        }

        inventory.setAlignment(Pos.CENTER);
        BorderPane.setMargin(inventory, new Insets(10, 0, 10,0));
        return inventory;
    }

    protected VBox rightPane() {
        VBox actions = new VBox();

        Button returnToInventory = returnPiecesToInventory();
        VBox.setMargin(returnToInventory, new Insets(20));

        Button shootLaser = getShootLaser();

        InfoLabel currentLivesLabel = currentLivesIfCampaignMode();

        actions.setAlignment(Pos.CENTER);
        actions.getChildren().addAll(returnToInventory, shootLaser, currentLivesLabel);

        BorderPane.setMargin(actions, new Insets(0, 10, 0,0));

        return actions;
    }

    protected InfoLabel currentLivesIfCampaignMode() {
        Campaign campaign = controller.getGameEngine().getCampaign();
        InfoLabel livesLabel = new InfoLabel("");
        if (campaign != null) {
            int currentLives = campaign.getLives();
            livesLabel = new InfoLabel("Lives: " + currentLives);
            actions.getChildren().add(livesLabel);
            return livesLabel;
        }
        return null;
    }


    protected Button getShootLaser() {
        Button shootLaser = new Button("Shoot laser!");
        shootLaser.setOnMouseClicked(event -> {
            GameModeResult result = controller.shootLaser();
            this.laser = result.laser;
            GameModeStatusCode gameModeStatusCode = result.statusCode;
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
        return (50 + 100*x);
    }
    private double gridYToPixels(double y) {
        return  500 - (50 + 100*y);
    }


    private void drawLaserFragment() {

        Canvas laserCanvas = new Canvas(500, 500);
        laserCanvases.add(laserCanvas);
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
                int index = (step - stepStart)*2;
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
                //System.out.println("Drawing line from (" + x0 + ", " + y0 + ") to (" + x1 + ", " + y1 + ")");
                drawnTo = true;
            }
            if (!drawnTo) break;
            step++;
            primaryStage.show();
        }
    }



    private void actionBasedOnGameModeResult(GameModeStatusCode gameModeStatusCode) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        if (gameModeStatusCode == GameModeStatusCode.CampaignModeFailed) {
            alert.setTitle("Game Over");
            alert.setHeaderText("Campaign Mode Failed");
            alert.setContentText("You have lost the game. Click OK to return to the main menu.");
            alert.showAndWait();
            this.primaryStage.getScene().setRoot(new SceneStartPane(primaryStage).getAnchorPaneRoot());
        } else if (gameModeStatusCode == GameModeStatusCode.RandomLevelFailed) {
            alert.setTitle("Game Over");
            alert.setHeaderText("Random Level Failed");
            alert.setContentText("You have lost the game. Click OK to return to the main menu.");
            alert.showAndWait();
            this.primaryStage.getScene().setRoot(new SceneStartPane(primaryStage).getAnchorPaneRoot());
        } else if (gameModeStatusCode == GameModeStatusCode.SpecificLevelFailed) {
            alert.setTitle("Game Over");
            alert.setHeaderText("Specific Level Failed");
            alert.setContentText("You have lost the game. Click OK to return to the main menu.");
            alert.showAndWait();
            this.primaryStage.getScene().setRoot(new SceneStartPane(primaryStage).getAnchorPaneRoot());
        } else if (gameModeStatusCode == GameModeStatusCode.RandomLevelCompleted) {
            alert.setTitle("Level Solved");
            alert.setHeaderText("Random Level Solved");
            alert.setContentText("Congratulations! You have solved the level. Click OK to return to the level menu.");
            alert.showAndWait();
            this.primaryStage.getScene().setRoot(new SceneLevelChoosePane(primaryStage, new SceneLevelChooseController()));
        } else if (gameModeStatusCode == GameModeStatusCode.SpecificLevelCompleted) {
            alert.setTitle("Level Solved");
            alert.setHeaderText("Random Level Solved");
            alert.setContentText("Congratulations! You have solved the level. Click OK to return to the level menu.");
            alert.showAndWait();
            this.primaryStage.getScene().setRoot(new SceneLevelChoosePane(primaryStage, new SceneLevelChooseController()));
        } else if (gameModeStatusCode == GameModeStatusCode.CampaignLevelSolved) {
            alert.setTitle("Level Solved");
            alert.setHeaderText("Campaign Level Solved");
            alert.setContentText("Congratulations! You have solved the level. Click OK to go to the next level.");
            alert.showAndWait();
            this.primaryStage.setScene(new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(controller.getGameEngine())).getScenePlayGame());
        } else if (gameModeStatusCode ==  GameModeStatusCode.CampaignLevelFailed) {
            alert.setTitle("Level Failed");
            alert.setHeaderText("Campaign Level Failed");
            alert.setContentText("You have the wrong solution, and therefore lost a life. Try Again!");
            alert.showAndWait();
            controller.resetBoard(laserGameBoard);
            this.primaryStage.setScene(new ScenePlayGameStandard(primaryStage, new ScenePlayGameStandardController(controller.getGameEngine())).getScenePlayGame());
        } else if (gameModeStatusCode ==  GameModeStatusCode.CampaignModeCompleted){
            alert.setTitle("Campaign Completed!");
            alert.setHeaderText("Campaign Completed!");
            alert.setContentText("Congratulations! You have solved the campaign. Click OK to return to the level menu.");
            alert.showAndWait();
            this.primaryStage.getScene().setRoot(new SceneLevelChoosePane(primaryStage, new SceneLevelChooseController()));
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

    public void setScenePlayGame(Scene scenePlayGame) {
        this.scenePlayGame = scenePlayGame;
    }
}
