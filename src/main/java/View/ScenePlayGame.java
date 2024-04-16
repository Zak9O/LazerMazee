package View;

import Main.GameEngine;
import Main.Level.Level;
import Main.Pieces.classToPNGPiecesFactory;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


public class ScenePlayGame {
    Level level;
    private Stage primaryStage;
    private GameEngine gameEngine;
    private Scene scenePlayGame;
    private Image image;


    public ScenePlayGame(Level level, Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.level = level;
        gameEngine = new GameEngine();
        gameEngine.setLevel(level);
        scenePlayGame = createScenePlayGame();
    }

    private Scene createScenePlayGame() {
        BorderPane root = new BorderPane();
        GridPane laserGameBoard = createBoardPane();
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


    public GridPane createBoardPane() {
        GridPane root = new GridPane();
        final int size = 5;

        Rectangle[][] squares = new Rectangle[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Rectangle square = new Rectangle();
                Color color = Color.WHITE;
                square.setFill(color);
                square.setStroke(Color.LIGHTGRAY);
                root.add(square, col, row);
                squares[row][col] = square;

                if ((gameEngine.getLevel().getInitialBoard().getPiece(row,col)) != null) {
                    image = classToPNGPiecesFactory.pieceClassToPNG(gameEngine.getLevel().getInitialBoard().getPiece(row, col).getClass());
                    ImageView imageView = new ImageView(image);

                    StackPane stackPane = new StackPane(imageView);
                    stackPane.setAlignment(Pos.CENTER);

                    imageView.fitWidthProperty().bind(square.widthProperty().multiply(0.9));
                    imageView.fitHeightProperty().bind(square.heightProperty().multiply(0.9));

                    root.add(imageView, col, row);
                    GridPane.setHalignment(imageView, HPos.CENTER);
                    GridPane.setValignment(imageView, VPos.CENTER);
                }

            }
        }

        // adds a "listener" (checks when a value (observable) is changed by lambda function then calls the helper function below
        primaryStage.widthProperty().addListener((observable, oldWidth, newWidth) -> updateTile(squares, size));
        primaryStage.heightProperty().addListener(((observable, oldHeight, newHeight) -> updateTile(squares, size)));

        return root;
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

    public HBox topPanel() {
        HBox root = new HBox();

        Button backButton = new Button("Return");
        backButton.setOnAction(e -> {
            SceneLevelChoose sceneLevel = new SceneLevelChoose(primaryStage);
            primaryStage.setScene(sceneLevel.getLevelScene());
        });

        int levelNum = gameEngine.getLevelNumber();
        String levelString = "Level " + levelNum;
        Label levelLabel = new Label(levelString);
        levelLabel.setStyle("-fx-font-size: 18px");
        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(backButton, levelLabel);

        return root;
    }

    public HBox insertPiecesToInventory() {
        HBox root = new HBox();
        double maxHeight = 75.0;
        double maxWidth = 75.0;

        for (int i = 0; i < gameEngine.getLevel().getInventory().size(); i++) {
            Image image = classToPNGPiecesFactory.pieceClassToPNG(gameEngine.getLevel().getInventory().get(i).getClass());
            ImageView imageView = new ImageView(image);
            imageView.setFitHeight(maxHeight);
            imageView.setFitWidth(maxWidth);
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

