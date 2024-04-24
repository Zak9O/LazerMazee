package View.Views;

import Main.Campaign.Campaign;
import Main.Pieces.*;
import Main.Verifier.Laser;
import Main.Verifier.LaserFragment;
import View.Controllers.SceneLevelChooseController;
import View.Controllers.ScenePlayGameController;
import View.GameState;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.animation.AnimationTimer;

import java.util.List;

public class ScenePlayGame {
    private final Stage primaryStage;
    private Scene scenePlayGame;
    private GridPane laserGameBoard;
    private final ScenePlayGameController controller;
    private final GameState gameState;
    private ImageView imageView;
    private int width = 700;
    private int height = 700;

    public ScenePlayGame(Stage primaryStage, ScenePlayGameController controller, GameState gameState) {
        this.primaryStage = primaryStage;
        this.controller = controller;
        this.gameState = gameState;
        scenePlayGame = createScenePlayGame();
        controller.setOriginalPiecesOnBoard(controller.getBoard().getPiecesOnBoard());
        updateBoard();
    }

    private Scene createScenePlayGame() {
        scenePlayGame = new Scene(new BorderPane(), width, height);
        primaryStage.setScene(scenePlayGame);
        BorderPane root = (BorderPane) scenePlayGame.getRoot();

        laserGameBoard = createCenterPane1();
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

    private void configureSizeOfWindow() {
        laserGameBoard.setMaxHeight(400);
        laserGameBoard.setMaxWidth(400);
        primaryStage.setMinWidth(width);
        primaryStage.setMinHeight(height);
    }

    private void updateBoard() {
        int inventoryHeight = 300;
        int actionBarWidth = 100;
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

    public GridPane createCenterPane1() {
        GridPane root = new GridPane();
        final int size = 5;

        Rectangle[][] squares = new Rectangle[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                int adjustedCol = 4 - col;
                Rectangle square = new Rectangle();
                styleOfSquares(square);
                root.add(square, row, col);
                squares[row][col] = square;

                checkForDragAndDropFromInventory(row, 4-col, square, root);

                if (controller.isThereAPieceAt(row, adjustedCol)) {
                    Piece piece = controller.getBoard().getPiece(row, adjustedCol);
                    Image image = classToPNGPiecesFactory.pieceClassToPNG(piece.getClass());
                    ImageView imageView = new ImageView(image);

                    controller.matchPictureWithPieceOrientation(imageView, piece);

                    if (piece.isRotatable()) {
                        setBorderForRotatablePiece(imageView);
                        imageView.setOnMouseClicked(event -> {
                            controller.rotatePieceOnMouseClick(piece, imageView);
                        });
                    }

                    if (controller.isATargetAndMirrorPiece(piece)) {
                        boolean isTargetMustBeHit = controller.isTargetMustBeHit((TargetAndMirror) piece);
                        if (isTargetMustBeHit){
                            StackPane stackPane = makeIndicatorForTargetAndMirrorPieces(imageView);
                            alignStackPane(stackPane);
                            fitImagesToSquares(square, imageView);
                            root.add(stackPane, row, col);

                        } else {
                            alignImageView(imageView);
                            fitImagesToSquares(square, imageView);
                            root.add(imageView, row, col);
                        }

                    } else {
                        alignImageView(imageView);
                        fitImagesToSquares(square, imageView);
                        root.add(imageView, row, col);
                    }
                }
            }
        }
        return root;
    }



    private static StackPane makeIndicatorForTargetAndMirrorPieces(ImageView imageView) {
        StackPane stackPane = new StackPane();
        Circle redDot = new Circle(10);
        Circle whiteDot = new Circle(5);
        redDot.setFill(Color.RED);
        whiteDot.setFill(Color.WHITE);
        stackPane.getChildren().addAll(imageView, redDot, whiteDot);
        return stackPane;
    }

    private void alignImageView(ImageView imageView) {
        GridPane.setHalignment(imageView, HPos.CENTER);
        GridPane.setValignment(imageView, VPos.CENTER);
    }

    private void alignStackPane(StackPane stackPane) {
        GridPane.setHalignment(stackPane, HPos.CENTER);
        GridPane.setValignment(stackPane, VPos.CENTER);
    }

    private void fitImagesToSquares(Rectangle square, ImageView imageView) {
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

    private void checkForDragAndDropFromInventory(int row, int col, Rectangle square, GridPane root) {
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

    private static void styleOfSquares(Rectangle square) {
        square.setFill(Color.WHITE);
        square.setStroke(Color.LIGHTGRAY);
        square.setStrokeWidth(4);
        square.setEffect(new DropShadow(10, Color.BLACK));
    }

    private HBox topPane() {
        HBox hb = new HBox();

        Button backButton = createReturnButton();

        Label levelLabel = createLevelInfo();

        Label targetsToBeHitLabel = createTargetsInfo();

        Label elapsedTimeLabel = createTimer();

        hb.setAlignment(Pos.CENTER);
        hb.getChildren().addAll(backButton, levelLabel, targetsToBeHitLabel, elapsedTimeLabel);
        return hb;
    }

    private Label createTargetsInfo() {
        int targetsToBeHitNum = controller.getGameEngine().getLevel().getTargetsToHit();
        String targetsString = "Targets to hit: " + targetsToBeHitNum;
        Label targetsToBeHitLabel = new Label(targetsString);
        targetsToBeHitLabel.setStyle("-fx-font-size: 22px");

        HBox.setMargin(targetsToBeHitLabel, new Insets(20));
        return targetsToBeHitLabel;
    }

    private static Label createTimer() {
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

    private Label createLevelInfo() {
        int levelNum = controller.getGameEngine().getLevelNumber();
        String levelString = "Level " + levelNum;
        Label levelLabel = new Label(levelString);
        levelLabel.setStyle("-fx-font-size: 22px");
        HBox.setMargin(levelLabel, new Insets(20));
        return levelLabel;
    }

    private Button createReturnButton() {
        Button backButton = new Button("Back");
        backButton.setOnAction(event -> {
            controller.resetBoard(laserGameBoard);
            SceneLevelChoose sceneLevelChoose = new SceneLevelChoose(primaryStage, new SceneLevelChooseController());
            primaryStage.setScene(sceneLevelChoose.getLevelScene());
            // gameState.resetCampaign();
        });
        HBox.setMargin(backButton, new Insets(40));
        return backButton;
    }

    private HBox bottomPane() {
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

    private VBox rightPane() {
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

    private Button getShootLaser() {
        Button shootLaser = new Button("Shoot laser!");
        shootLaser.setOnAction(controller::shootLaser);
        shootLaser.setOnAction(event -> {
            shootLaser.setOnAction(controller::shootLaser);
            drawRedDots();
        });


        VBox.setMargin(shootLaser, new Insets(20));
        return shootLaser;
    }

    private Button returnPiecesToInventory() {
        Button returnToInventory = new Button("Return pieces to Inventory");
        returnToInventory.setOnAction(event -> {
            controller.resetBoard(laserGameBoard);
            HBox inventory = bottomPane();
            BorderPane root = (BorderPane) scenePlayGame.getRoot();
            root.setBottom(inventory);
        });
        return returnToInventory;
    }

    private void currentLivesIfCampaignMode(VBox actions) {
        Campaign campaign = gameState.getCampaign();
        if (campaign != null) {
            int currentLives = campaign.getLives();
            Label livesLabel = new Label("Lives: " + currentLives);
            VBox.setMargin(livesLabel, new Insets(20));
            actions.getChildren().add(livesLabel);
        }
    }


    private void drawRedDots() {
        // Define the coordinates for the red dots
        int[][] dotCoordinates = {
                {2, 2}, // First dot
                {1, 2}, // Second dot
                {3, 3}  // Third dot (example)
        };

        // Loop through the dotCoordinates array and draw red dots at each specified position
        for (int[] coordinates : dotCoordinates) {
            Circle redDot = new Circle(5);
            redDot.setFill(Color.RED); // Set the fill color to red
            GridPane.setColumnIndex(redDot, coordinates[0]); // Set the column index
            GridPane.setRowIndex(redDot, coordinates[1]);    // Set the row index
            laserGameBoard.getChildren().add(redDot);  // Add the red dot to the grid pane
        }
    }



    public Scene getScenePlayGame() {
        return scenePlayGame;
    }

    public void setScenePlayGame(Scene scenePlayGame) {
        this.scenePlayGame = scenePlayGame;
    }
}
