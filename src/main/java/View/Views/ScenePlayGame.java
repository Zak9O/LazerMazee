package View.Views;

import Main.Pieces.*;
import View.Controllers.ScenePlayGameController;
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
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.animation.AnimationTimer;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ScenePlayGame {
    private final Stage primaryStage;
    private Scene scenePlayGame;
    private GridPane laserGameBoard;
    private final ScenePlayGameController controller;
    private ImageView imageView;

    public ScenePlayGame(Stage primaryStage, ScenePlayGameController controller) {
        this.primaryStage = primaryStage;
        this.controller = controller;
        scenePlayGame = createScenePlayGame();
        controller.setOriginalPiecesOnBoard(controller.getBoard().getPiecesOnBoard());
        updateCenterPane(laserGameBoard);
        updateBoard();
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
        VBox actions = rightPane();

        root.setTop(info);
        root.setCenter(laserGameBoard);
        root.setBottom(cards);
        root.setRight(actions);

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
        primaryStage.setMinHeight(800);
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

                checkForDragAndDropFromInventory(row, col, square, root);

                }
            }
        return root;
    }


    private void updateCenterPane(GridPane root) {
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                if (controller.isThereAPieceAt(row, col)) {
                    Piece piece = controller.getBoard().getPiece(row, col);
                    Image image = classToPNGPiecesFactory.pieceClassToPNG(piece.getClass());
                    ImageView imageView = new ImageView(image);

                    imageView.setFitWidth(80);
                    imageView.setFitHeight(80);

                    if (piece.isRotatable()) {
                        controller.setBorderForRotatablePiece(imageView);
                        imageView.setOnMouseClicked(event -> {
                            controller.rotatePieceOnMouseClick(piece, imageView);
                        });
                    }
                    root.add(imageView, row, col);
                    GridPane.setHalignment(imageView, HPos.CENTER);
                    GridPane.setValignment(imageView, VPos.CENTER);
                }
            }
        }
    }



    private void checkForDragAndDropFromInventory(int row, int col, Rectangle square, GridPane root) {
        square.setOnDragDropped(event -> {
            controller.pieceDroppedOnSquare(event, row, col, square, root);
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
            controller.setOriginalPiecesOnBoard(controller.getOriginalPiecesOnBoard());
            SceneLevelChoose sceneLevelChoose = new SceneLevelChoose(primaryStage);
            primaryStage.setScene(sceneLevelChoose.getLevelScene());
        });
        HBox.setMargin(backButton, new Insets(20));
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

        Button returnToInventory = new Button("Return pieces to Inventory");
        returnToInventory.setOnAction(event -> {
            List<Piece> currentPiecesOnBoard = controller.getBoard().getPiecesOnBoard();
            List<Piece> piecesFromInventory = new ArrayList<>(currentPiecesOnBoard);
            piecesFromInventory.removeAll(controller.getOriginalPiecesOnBoard());

            // Retrieve the images added to the board and their corresponding positions
            List<Node> imagesToRemove = new ArrayList<>();
            List<Point> positionsToRemove = new ArrayList<>();
            for (Node node : laserGameBoard.getChildren()) {
                if (node instanceof ImageView) {
                    int row = GridPane.getRowIndex(node);
                    int col = GridPane.getColumnIndex(node);
                    Piece piece = controller.getBoard().getPiece(col, row); // Adjusted row and column order
                    if (piecesFromInventory.contains(piece)) {
                        positionsToRemove.add(new Point(col, row)); // Adjusted row and column order
                        imagesToRemove.add(node);
                    }
                }
            }

            // Remove the images from the board
            laserGameBoard.getChildren().removeAll(imagesToRemove);

            // Remove the pieces from the board
            for (Point position : positionsToRemove) {
                Piece pieceToRemove = controller.getBoard().getPiece(position.y, position.x); // Adjusted row and column order
                controller.getBoard().removePiece(position.y, position.x); // Adjusted row and column order
                // Remove the piece from the original list of pieces on the board
                controller.getOriginalPiecesOnBoard().remove(pieceToRemove);
                System.out.println(pieceToRemove + " was removed at row " + position.y + " col " + position.x);
            }

            // Refresh the inventory display
            HBox inventory = bottomPane();
            BorderPane root = (BorderPane) scenePlayGame.getRoot();
            root.setBottom(inventory);

            // Print out the added pieces
            System.out.println("Added pieces:");
            for (Piece piece : piecesFromInventory) {
                System.out.println("Piece: " + piece);
            }
            System.out.println("Inventory after reset");
            System.out.println(controller.getGameEngine().getLevel().getInventory());
            System.out.println("Board after reset");
            System.out.println(controller.getBoard().getPiecesOnBoard());
        });



        VBox.setMargin(returnToInventory, new Insets(20));

        Button shootLaser = new Button("Shoot laser!");
        shootLaser.setOnAction(event -> {

        });
        VBox.setMargin(shootLaser, new Insets(20));

        actions.setAlignment(Pos.CENTER);
        actions.getChildren().addAll(returnToInventory, shootLaser);

        BorderPane.setAlignment(actions, Pos.CENTER_RIGHT);
        BorderPane.setMargin(actions, new Insets(0, 10, 0,0));

        return actions;
    }




    public Scene getScenePlayGame() {
        return scenePlayGame;
    }

    public void setScenePlayGame(Scene scenePlayGame) {
        this.scenePlayGame = scenePlayGame;
    }
}

