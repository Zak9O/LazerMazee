package View.Views;

import Main.Campaign.Campaign;
import Main.Orientation;
import Main.Pieces.*;
import View.Controllers.SceneLevelChooseController;
import View.Controllers.ScenePlayGameStandardController;
import View.GameState;
import javafx.animation.*;
import javafx.collections.ObservableList;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.awt.*;
import java.util.List;
import java.util.Stack;


public class ScenePlayGame {
    protected Stage primaryStage;
    protected Scene scenePlayGame;
    protected GridPane laserGameBoard;
    protected StackPane laserGameSandbox;
    protected ScenePlayGameStandardController controller;
    protected GameState gameState;
    protected List<Double> laserDraw;
    protected final int height = 800;
    protected final int width = 1000;

    public ScenePlayGame(Stage primaryStage, ScenePlayGameStandardController controller, GameState gameState) {
        this.primaryStage = primaryStage;
        this.controller = controller;
        this.gameState = gameState;
        this.laserGameBoard = new GridPane();
        this.laserGameSandbox = new StackPane();
        scenePlayGame = createScenePlayGame();
        controller.setOriginalPiecesOnBoard(controller.getBoard().getPiecesOnBoard());
        updateBoard();
    }

    protected Scene createScenePlayGame() {
        scenePlayGame = new Scene(new BorderPane(), width, height);
        primaryStage.setScene(scenePlayGame);
        BorderPane root = (BorderPane) scenePlayGame.getRoot();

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
        int levelNum = controller.getGameEngine().getLevelNumber();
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
            LevelChoosePane sceneLevelChoose = new LevelChoosePane(primaryStage, new SceneLevelChooseController());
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

        currentLivesIfCampaignMode(actions);

        actions.setAlignment(Pos.CENTER);
        actions.getChildren().addAll(returnToInventory, shootLaser);

        BorderPane.setMargin(actions, new Insets(0, 10, 0,0));

        return actions;
    }

    protected Button getShootLaser() {
        Button shootLaser = new Button("Shoot laser!");
        shootLaser.setOnAction(event -> {
            laserDraw = controller.shootLaser();
            drawLaserFragment();
            checkForPixels();
            //System.out.println(controller);
            //System.out.println(laserDraw);
            // System.out.println(laserDraw.size());
        });

        VBox.setMargin(shootLaser, new Insets(20));
        return shootLaser;
    }

    public void checkForPixels() {
        int pieceSize = 60;
        // 92 pixels from mid to mid

        for (Piece piece : controller.getBoard().getPiecesOnBoard())
            if (piece instanceof LaserPiece) {
                Point laserPiecePoint = controller.getBoard().positionOfPiece(piece);
                System.out.println(laserPiecePoint);
                Point laserPiecePointPixels = gridCoordinatesToPixels(laserPiecePoint.y, laserPiecePoint.x, pieceSize);
                System.out.println(laserPiecePointPixels);
                laserGameBoard.setOnMouseClicked(event -> {
                    double x = event.getX();
                    double y = event.getY();
                    System.out.println("Clicked at: (" + x + ", " + y + ")");
                });
            }
    }

    private Point gridCoordinatesToPixels(int row, int col, double pieceSize) {
        double squareSize = laserGameBoard.getWidth() / 5;
        double x = col * squareSize + squareSize / 2 - pieceSize / 2;
        double y = (4 - row) * squareSize + (squareSize - pieceSize) / 2;
        return new Point((int) x + 28, (int) y + 28);
    }

    private void drawLaserFragment() {
        int pieceSize = 100;

        for (int i = 0; i < laserDraw.size() / 2 - 1; i++) {
            int row1 = (int) (4 - laserDraw.get(i * 2 + 1));
            int col1 = (int) (0 + laserDraw.get(i * 2));
            int row2 = (int) (4 - laserDraw.get((i + 1) * 2 + 1));
            int col2 = (int) (0 + laserDraw.get((i + 1) * 2));

            if (isWithInGridPaneCoordinates(laserDraw.get(i * 2 + 1), laserDraw.get(i * 2))) {
                // Calculate the center coordinates of the cells
                double x1 = col1 * pieceSize + pieceSize / 2;
                double y1 = row1 * pieceSize + pieceSize / 2;
                double x2 = col2 * pieceSize + pieceSize / 2;
                double y2 = row2 * pieceSize + pieceSize / 2;

                // Create a new polyline for each segment
                Polyline polyline = new Polyline();
                polyline.getPoints().addAll(x1, y1, x2, y2);
                polyline.setStroke(Color.RED);
                polyline.setStrokeWidth(4);
                polyline.setFill(null);

                // Add the polyline to the correct grid cell
                StackPane pane = new StackPane();
                pane.getChildren().add(polyline);
                laserGameBoard.add(pane, col1, row1);


                //laserGameBoard.addEventHandler();
            }
        }
    }



    private boolean isWithInGridPaneCoordinates(double x, double y) {
        return x >= 0 && x <= 4 && y >= 0 && y <= 4;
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

    protected void currentLivesIfCampaignMode(VBox actions) {
        Campaign campaign = gameState.getCampaign();
        if (campaign != null) {
            int currentLives = campaign.getLives();
            Label livesLabel = new Label("Lives: " + currentLives);
            VBox.setMargin(livesLabel, new Insets(20));
            actions.getChildren().add(livesLabel);
        }
    }


    public Scene getScenePlayGame() {
        return scenePlayGame;
    }

    public void setScenePlayGame(Scene scenePlayGame) {
        this.scenePlayGame = scenePlayGame;
    }
}
