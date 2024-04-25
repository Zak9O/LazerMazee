package View.Views;

import Main.Campaign.Campaign;
import Main.Orientation;
import Main.Pieces.*;
import Main.Verifier.Laser;
import Main.Verifier.LaserFragment;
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
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Stack;


public class ScenePlayGame {
    protected Stage primaryStage;
    protected Scene scenePlayGame;
    protected StackPane laserGameBoard;
    protected StackPane laserGameSandbox;
    protected ScenePlayGameStandardController controller;
    protected GameState gameState;
    protected List<Double> laserDraw;
    protected final int width = 1000;
    protected final int height = 800;

    protected final int pieceSize = 100;
    public ScenePlayGame(Stage primaryStage, ScenePlayGameStandardController controller, GameState gameState) {
        this.primaryStage = primaryStage;
        this.controller = controller;
        this.gameState = gameState;
        this.laserGameBoard = new StackPane();
        this.laserGameSandbox = new StackPane();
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
        VBox actions = rightPane();

        root.setTop(info);
        root.setCenter(laserGameBoard);
        root.setBottom(cards);
        root.setRight(actions);

        configureSizeOfWindow();

        primaryStage.show();

        return scenePlayGame;
    }

    protected void removePolyline() {
        ObservableList<Node> children = laserGameBoard.getChildren();
        children.removeIf(node -> node instanceof StackPane && ((StackPane) node).getChildren().get(0) instanceof Polyline);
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
    
    private Laser laser;

    protected Button getShootLaser() {
        Button shootLaser = new Button("Shoot laser!");
        shootLaser.setOnAction(event -> {
            laser = controller.shootLaser();
            drawLaserFragment();
            //checkForPixels();
            //System.out.println(controller);
            System.out.println(laserDraw);
            // System.out.println(laserDraw.size());
        });

        VBox.setMargin(shootLaser, new Insets(20));
        return shootLaser;
    }

    public void checkForPixels1() {
        for (Piece piece : controller.getBoard().getPiecesOnBoard())
            if (piece instanceof LaserPiece) {
                Point laserPiecePoint = controller.getBoard().positionOfPiece(piece);
                System.out.println(laserPiecePoint);
                //Point laserPiecePointPixels = gridCoordinatesToPixels(laserPiecePoint.y, laserPiecePoint.x, pieceSize);
                //System.out.println(laserPiecePointPixels);
                laserGameBoard.setOnMouseClicked(event -> {
                    double x = event.getX();
                    double y = event.getY();
                    System.out.println(" (" + (int) x + ", " + (int) (400 - y) + ")");
                });
            }
    }

    private double gridXToPixels(double x) {
        return (50 + 100*x);
    }
    private double gridYToPixels(double y) {
        return  500 - (50 + 100*y);
    }


    private void drawLaserFragment() {

        Canvas canvas = new Canvas(500, 500);
        canvas.setOpacity(1);
        laserGameBoard.getChildren().addAll(new Group(canvas));
        StackPane.setAlignment(canvas, Pos.TOP_LEFT);
        var ctx = canvas.getGraphicsContext2D();
        System.out.println(laser);
        
        int step = 1;
        while (true) {
            boolean drawnTo = false;
            for (LaserFragment fragment : laser.getFragments()) {
                int stepStart = fragment.getDrawnAtTimeStep();
                List<Double> trace = fragment.getTrace();
                int index = step*2 - stepStart;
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
                System.out.println("Drawing line from (" + x0 + ", " + y0 + ") to (" + x1 + ", " + y1 + ")");
                drawnTo = true;
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            if (!drawnTo) break;
            step++;
            primaryStage.show();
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
