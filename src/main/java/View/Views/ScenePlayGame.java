package View.Views;

import Main.Orientation;
import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;
import Main.Pieces.classToPNGPiecesFactory;
import View.Controllers.PlayGameController;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.animation.AnimationTimer;
import jdk.internal.icu.impl.UBiDiProps;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Translate;

import java.awt.*;

public class ScenePlayGame {
    private final Stage primaryStage;
    private Scene scenePlayGame;
    private Image image;
    private GridPane laserGameBoard;
    private Piece piece;
    private ImageView imageView;
    private final PlayGameController controller;

    public ScenePlayGame(Stage primaryStage, PlayGameController controller) {
        this.primaryStage = primaryStage;
        this.controller = controller;
        scenePlayGame = createScenePlayGame();
        updateBoard();
        // updateCenterPane(laserGameBoard);
    }

    private Scene createScenePlayGame() {
        if (scenePlayGame != null) {
            BorderPane root = (BorderPane) scenePlayGame.getRoot();
            root.getChildren().clear();
        } else {
            scenePlayGame = new Scene(new BorderPane(), 800, 700);
            primaryStage.setScene(scenePlayGame);
        }

        BorderPane root = (BorderPane) scenePlayGame.getRoot();
        laserGameBoard = createCenterPane();
        HBox cards = bottomPane();
        HBox info = topPane();

        root.setTop(info);
        root.setCenter(laserGameBoard);
        root.setBottom(cards);

        configureSizeOfWindow();
        applyCSSStyling(cards);

        primaryStage.show();

        return scenePlayGame;
    }

    private void applyCSSStyling(HBox cards) {
        laserGameBoard.setStyle("-fx-background-color: #333;");
        cards.setStyle("-fx-spacing: 10;");
    }

    private void configureSizeOfWindow() {
        laserGameBoard.setMaxHeight(400);
        laserGameBoard.setMaxWidth(400);
        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(700);
    }

    private void updateBoard() {
        int inventoryHeight = 200;
        int size = 5;
        double maxWidth = primaryStage.getWidth();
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


//    public void updateCenterPane(GridPane root) {
//        for (Node node : root.getChildren()) {
//            if (node instanceof ImageView) {
//                ImageView imageView = (ImageView) node;
//                Point p = controller.getGameEngine().getLevel().getInitialBoard().positionOfPiece(piece);
//                if (piece.isRotatable()) {
//                imageView.setOnMouseClicked(event -> {
//                    controller.rotatePieceOnMouseClick(piece, imageView);
//                });
//            }
//        }
//    }


    public GridPane createCenterPane() {
        GridPane root = new GridPane();
        final int size = 5;

        Rectangle[][] squares = new Rectangle[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Rectangle square = new Rectangle();
                styleOfSquares(square);
                root.add(square, row, col);
                squares[row][col] = square;

                int finalRow = row;
                int finalCol = col;

                square.setOnDragDropped(event -> {
                    controller.pieceDroppedOnSquare(event, finalRow, finalCol, square, root);
                    if (event.isDropCompleted()) {
                        controller.removePiece(finalRow, finalCol, root);
                    }
                });


                square.setOnDragOver(event -> {
                    if (event.getGestureSource() != null && event.getDragboard().hasImage()) {
                        event.acceptTransferModes(TransferMode.MOVE);
                    }
                    event.consume();
                });


                if (controller.isThereAPieceAt(row, col)) {
                    piece = controller.getBoard().getPiece(row, col);
                    image = classToPNGPiecesFactory.pieceClassToPNG(piece.getClass());
                    imageView = new ImageView(image);
                    imageView.fitWidthProperty().bind(square.widthProperty().multiply(0.9));
                    imageView.fitHeightProperty().bind(square.heightProperty().multiply(0.9));
                    if (piece.isRotatable()) {
                        controller.setBorderForRotatablePiece(imageView);
                    }

                    imageView.setOnMouseClicked(event -> {
                        controller.rotatePieceOnMouseClick(piece, imageView);
                    });

                    root.add(imageView, row, col);
                    GridPane.setHalignment(imageView, HPos.CENTER);
                    GridPane.setValignment(imageView, VPos.CENTER);
                }
            }
        }
        return root;
    }


    private static void styleOfSquares(Rectangle square) {
        square.setFill(Color.WHITE);
        square.setStroke(Color.LIGHTGRAY);
        square.setStrokeWidth(4);
        square.setEffect(new DropShadow(10, Color.BLACK));
    }


    public HBox topPane() {
        HBox hb = new HBox();

        Button backButton = createReturnButton();

        Label levelLabel = createLevelInfo();

        Label elapsedTimeLabel = createTimer();

        hb.setAlignment(Pos.CENTER);
        hb.getChildren().addAll(backButton, levelLabel, elapsedTimeLabel);
        return hb;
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
        Button backButton = new Button("Return");
        backButton.setOnAction(event -> {
            SceneLevelChoose sceneLevelChoose = new SceneLevelChoose(primaryStage);
            primaryStage.setScene(sceneLevelChoose.getLevelScene());
        });
        HBox.setMargin(backButton, new Insets(20));
        return backButton;
    }


    public HBox bottomPane() {
        HBox inventory = new HBox();
        double maxHeight = 75.0;
        double maxWidth = 75.0;

        for (int i = 0; i < controller.getGameEngine().getLevel().getInventory().size(); i++) {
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
        return inventory;
    }



    public Scene getScenePlayGame() {
        return scenePlayGame;
    }

    public void setScenePlayGame(Scene scenePlayGame) {
        this.scenePlayGame = scenePlayGame;
    }
}

