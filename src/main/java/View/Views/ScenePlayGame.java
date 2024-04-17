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
import javafx.scene.effect.DropShadow;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.animation.AnimationTimer;
import jdk.internal.icu.impl.UBiDiProps;

public class ScenePlayGame {
    private final Stage primaryStage;
    private Scene scenePlayGame;
    private Image image;
    private GridPane laserGameBoard;

    private final PlayGameController controller;

    public ScenePlayGame(Stage primaryStage, PlayGameController controller) {
        this.primaryStage = primaryStage;
        this.controller = controller;
        scenePlayGame = createScenePlayGame();
        updateBoard();
    }

    private Scene createScenePlayGame() {
        if (scenePlayGame != null) {
            // If the scene already exists, remove all children from the root
            BorderPane root = (BorderPane) scenePlayGame.getRoot();
            root.getChildren().clear();
        } else {
            // If the scene doesn't exist, create a new one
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
        double maxWidth = primaryStage.getWidth();
        double maxHeight = primaryStage.getHeight() - inventoryHeight;
        double tileSize = Math.min(maxWidth / 5, maxHeight / 5);

        for (Node node : laserGameBoard.getChildren()) {
            if (node instanceof Rectangle) {
                Rectangle square = (Rectangle) node;
                square.setWidth(tileSize);
                square.setHeight(tileSize);
            }
        }
    }

    public GridPane createCenterPane() {
        GridPane root = new GridPane();
        final int size = 5;

        Rectangle[][] squares = new Rectangle[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Rectangle square = new Rectangle();
                Color color = Color.WHITE;
                square.setFill(color);
                square.setStroke(Color.LIGHTGRAY);
                square.setStrokeWidth(4);
                root.add(square, row, col);
                squares[row][col] = square;

                final int finalRow = row;
                final int finalCol = col;
                square.setOnDragDropped(event -> {
                    controller.pieceDroppedOnSquare(event, finalRow, finalCol, square, root);
                });

                square.setOnDragOver(event -> {
                    if (event.getGestureSource() != null && event.getDragboard().hasImage()) {
                        event.acceptTransferModes(TransferMode.MOVE);
                    }
                    event.consume();
                });

                if (controller.isThereAPieceAt(row, col)) {
                    Piece piece = controller.getBoard().getPiece(row, col);
                    image = classToPNGPiecesFactory.pieceClassToPNG(piece.getClass());
                    ImageView imageView = new ImageView(image);
                    if (piece.isRotatable()) {
                        controller.setBorderForRotatablePiece(imageView);
                    }

                    imageView.fitWidthProperty().bind(square.widthProperty().multiply(0.9));
                    imageView.fitHeightProperty().bind(square.heightProperty().multiply(0.9));

                    imageView.setOnMouseClicked(event -> {
                        controller.rotatePieceOnMouseClick(piece, imageView);
                    });
                    removePieceOnHover(imageView, root, row, col);

                    root.add(imageView, row, col);
                    GridPane.setHalignment(imageView, HPos.CENTER);
                    GridPane.setValignment(imageView, VPos.CENTER);
                }
            }
        }
        return root;
    }

    public void removePieceOnHover(ImageView imageView, GridPane root, int row, int col) {
        imageView.setOnMouseEntered(event -> {
            if (controller.isThereAPieceAt(row, col)) {
                root.getChildren().remove(imageView);
                controller.getBoard().removePiece(row, col); // Remove the piece from the board
            }
        });

        imageView.setOnMouseExited(event -> {
            if (!controller.isThereAPieceAt(row, col)) {
                root.add(imageView, col, row); // Note: col, row instead of row, col
                controller.getBoard().placePiece(controller.getBoard().getPiece(row, col), row, col); // Add the piece back to the board
            }
        });
    }




    public HBox topPane() {
        HBox root = new HBox();

        Button backButton = new Button("Return");
        backButton.setOnAction(event -> {
            SceneLevelChoose sceneLevelChoose = new SceneLevelChoose(primaryStage);
            primaryStage.setScene(sceneLevelChoose.getLevelScene());
        });
        HBox.setMargin(backButton, new Insets(20));

        int levelNum = controller.getGameEngine().getLevelNumber();
        String levelString = "Level " + levelNum;
        Label levelLabel = new Label(levelString);
        levelLabel.setStyle("-fx-font-size: 22px");
        HBox.setMargin(levelLabel, new Insets(20));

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

        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(backButton, levelLabel, elapsedTimeLabel);
        return root;
    }


    public HBox bottomPane() {
        HBox root = new HBox();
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
            root.getChildren().add(imageView);
        }
        root.setAlignment(Pos.CENTER);
        return root;
    }


    public Scene getScenePlayGame() {
        return scenePlayGame;
    }

    public void setScenePlayGame(Scene scenePlayGame) {
        this.scenePlayGame = scenePlayGame;
    }
}

