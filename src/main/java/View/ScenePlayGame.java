package View;

import Main.Board;
import Main.GameEngine;
import Main.Level.Level;
import Main.Orientation;
import Main.Pieces.Piece;
import Main.Pieces.classToPNGPiecesFactory;
import Main.RotationStatusCode;
import View.Controllers.SceneLevelChooseController;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.WritableImage;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.transform.Rotate;
import javafx.animation.AnimationTimer;

public class ScenePlayGame {
    Level level;
    private Stage primaryStage;
    private GameEngine gameEngine;
    private Scene scenePlayGame;
    private Image image;
    private GridPane laserGameBoard;
    private Board board;

    public ScenePlayGame(Level level, Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.level = level;
        gameEngine = new GameEngine();
        gameEngine.setLevel(level);
        scenePlayGame = createScenePlayGame();
        updateBoard();
    }


    private Scene createScenePlayGame() {
        BorderPane root = new BorderPane();
        laserGameBoard = createBoardPane();
        HBox cards = insertPiecesToInventory();
        HBox info = topPanel();

        root.setTop(info);
        root.setCenter(laserGameBoard);
        root.setBottom(cards);

        laserGameBoard.setMaxHeight(400);
        laserGameBoard.setMaxWidth(400);

        primaryStage.setMinWidth(800);
        primaryStage.setMinHeight(700);

        // Apply CSS styling
        laserGameBoard.setStyle("-fx-background-color: #333;");
        cards.setStyle("-fx-spacing: 10;");

        Scene scene = new Scene(root, 800, 700);

        primaryStage.setScene(scene);
        primaryStage.show();

        return scene;
    }


    private void updateBoard() {
        double maxWidth = primaryStage.getWidth();
        double maxHeight = primaryStage.getHeight() - 175;
        double tileSize = Math.min(maxWidth / 5, maxHeight / 5);

        for (Node node : laserGameBoard.getChildren()) {
            if (node instanceof Rectangle) {
                Rectangle square = (Rectangle) node;
                square.setWidth(tileSize);
                square.setHeight(tileSize);
            }
        }
    }

    // CENTER PANE
    public GridPane createBoardPane() {
        GridPane root = new GridPane();
        board = new Board();
        final int size = 5;

        Rectangle[][] squares = new Rectangle[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Rectangle square = new Rectangle();
                Color color = Color.WHITE;
                square.setFill(color);
                square.setStroke(Color.LIGHTGRAY);
                root.add(square, row, col);
                squares[row][col] = square;

                if ((gameEngine.getLevel().getInitialBoard().getPiece(row,col)) != null) {
                    // ask if this is correct :(
                    board.placePiece(gameEngine.getLevel().getInitialBoard().getPiece(row, col),row, col);

                    image = classToPNGPiecesFactory.pieceClassToPNG(gameEngine.getLevel().getInitialBoard().getPiece(row, col).getClass());
                    ImageView imageView = new ImageView(image);

                    Orientation orientation = gameEngine.getLevel().getInitialBoard().getOrientationOf(gameEngine.getLevel().getInitialBoard().getPiece(row,col));
                    double rotation = orientation.degrees;

                    imageView.fitWidthProperty().bind(square.widthProperty().multiply(0.9));
                    imageView.fitHeightProperty().bind(square.heightProperty().multiply(0.9));
                    Button rotateButton = getButtonOnBoard(row, col, imageView);
                    imageView.setRotate(rotation);

                    StackPane stackPane = new StackPane();
                    stackPane.getChildren().addAll(imageView, rotateButton);

                    root.add(stackPane, row, col);
                    GridPane.setHalignment(imageView, HPos.CENTER);
                    GridPane.setValignment(imageView, VPos.CENTER);
                }
                if (board.getPiece(row, col) != null) {
                    // ADD INSERT PIECE HERE
                }
            }
        }

        primaryStage.widthProperty().addListener((observable, oldWidth, newWidth) -> updateTile(squares, size));
        primaryStage.heightProperty().addListener(((observable, oldHeight, newHeight) -> updateTile(squares, size)));

        return root;
    }

    private Button getButtonOnBoard(int row, int col, ImageView imageView) {
        Button rotateButton = new Button();
        rotateButton.setOpacity(0);
        rotateButton.setPrefSize(70, 70);
        rotateButton.setOnAction(event -> {
            Piece piece = board.getPiece(row, col);
            if ( piece != null && piece.isRotatable() ) {
                board.rotatePiece(piece, Orientation.Rotate90DegreesClockWise(board.getOrientationOf(piece)));
                imageView.setRotate((imageView.getRotate() + 90) % 360);
            }
        });
        return rotateButton;
    }

    private void updateTile(Rectangle[][] squares, int size) {
        double maxWidth = primaryStage.getWidth() ;
        double maxHeight = primaryStage.getHeight() - 175;
        double tileSize = Math.min(maxWidth / size, maxHeight / size);

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                squares[row][col].setWidth(tileSize);
                squares[row][col].setHeight(tileSize);
            }
        }

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                squares[row][col].setStrokeWidth(1);
            }
        }
    }


    // TOP PANE
    public HBox topPanel() {
        HBox root = new HBox();

        Button backButton = new Button("Return");
        backButton.setOnAction(event -> {
            SceneLevelChoose sceneLevelChoose = new SceneLevelChoose(primaryStage, new SceneLevelChooseController());
            primaryStage.setScene(sceneLevelChoose.getLevelScene());
        });
        HBox.setMargin(backButton, new Insets(10));


        int levelNum = gameEngine.getLevelNumber();
        String levelString = "Level " + levelNum;
        Label levelLabel = new Label(levelString);
        levelLabel.setStyle("-fx-font-size: 18px");
        HBox.setMargin(levelLabel, new Insets(10));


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
        HBox.setMargin(elapsedTimeLabel, new Insets(10));


        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(backButton, levelLabel, elapsedTimeLabel);
        return root;
    }


    // BOTTOM PANE
    public HBox insertPiecesToInventory() {
        HBox root = new HBox();
        double maxHeight = 75.0;
        double maxWidth = 75.0;

        for (int i = 0; i < gameEngine.getLevel().getInventory().size(); i++) {
            Image image = classToPNGPiecesFactory.pieceClassToPNG(gameEngine.getLevel().getInventory().get(i).getClass());
            ImageView imageView = new ImageView(image);
            imageView.setFitHeight(maxHeight);
            imageView.setFitWidth(maxWidth);
            Button moveButton = getButtonOnInventory(i, imageView);
            root.getChildren().add(new StackPane(imageView, moveButton));
        }
        root.setAlignment(Pos.CENTER);
        return root;
    }


    private Button getButtonOnInventory(int index, ImageView imageView) {
        Button moveButton = new Button();
        // rotateButton.setOpacity(0);
        moveButton.setPrefSize(40, 40);
        moveButton.setOnDragDetected(event -> {
            Dragboard db = imageView.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.putImage(imageView.getImage());
            db.setContent(content);
            event.consume();
        });

        return moveButton;
    }



    public Scene getScenePlayGame() {
        return scenePlayGame;
    }

    public void setScenePlayGame(Scene scenePlayGame) {
        this.scenePlayGame = scenePlayGame;
    }
}

