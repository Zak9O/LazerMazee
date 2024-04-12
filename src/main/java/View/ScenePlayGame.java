package View;

import Main.GameEngine;
import Main.Level.Level;
import Main.Pieces.Piece;
import Main.Pieces.classToPNGPiecesFactory;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.File;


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

        BorderPane grid = new BorderPane();
        GridPane laserGameBoard = createBoardPane();
        HBox cards = insertPiecesToInventory();

        grid.setCenter(laserGameBoard);
        grid.setBottom(cards);

        // Apply CSS styling
        laserGameBoard.setStyle("-fx-background-color: #333;");
        cards.setStyle("-fx-spacing: 10;");

        primaryStage.setScene(new Scene(grid, 800, 600)); // Adjust the size as needed
        primaryStage.show();

        return new Scene(grid, 400, 400); // Adjust the size as needed


    }


    public GridPane createBoardPane() {
        GridPane root = new GridPane();
        final int size = 5;
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Rectangle square = new Rectangle();
                Color color;
                if ((row + col) % 2 == 0) color = Color.WHITE;
                else color = Color.BLACK;
                square.setFill(color);
                root.add(square, col, row);
                square.widthProperty().bind(root.widthProperty().divide(size));
                square.heightProperty().bind(root.heightProperty().divide(size));

                if ((gameEngine.getLevel().getInitialBoard().getPiece(row,col)) != null) {
                    image = classToPNGPiecesFactory.pieceClassToPNG(gameEngine.getLevel().getInitialBoard().getPiece(row, col).getClass());
                    ImageView imageView = new ImageView(image);
                    root.getChildren().add(imageView);
                    GridPane.setRowIndex(imageView, row); // Set row index
                    GridPane.setColumnIndex(imageView, col); // set colum index
                }

            }
        }
        return root;
    }


    public HBox insertPiecesToInventory() {
        HBox root = new HBox();

        for (int i = 0; i < gameEngine.getLevel().getInventory().size(); i++) {
            Image image = classToPNGPiecesFactory.pieceClassToPNG(gameEngine.getLevel().getInventory().get(i).getClass());
            ImageView imageView = new ImageView(image);
            root.getChildren().add(imageView);
        }
        return root;
    }


    public Scene getScenePlayGame() {
        return scenePlayGame;
    }

    public void setScenePlayGame(Scene scenePlayGame) {
        this.scenePlayGame = scenePlayGame;
    }
}

