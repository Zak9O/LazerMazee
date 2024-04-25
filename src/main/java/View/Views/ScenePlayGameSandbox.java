package View.Views;

import Main.Pieces.classToPNGPiecesFactory;
import View.Controllers.ScenePlayGameStandardController;
import View.GameState;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


public class ScenePlayGameSandbox extends ScenePlayGame {

    private Scene scenePlayGameSandbox;
    private Canvas canvas;
    private GraphicsContext gc;

    public ScenePlayGameSandbox(Stage primaryStage, ScenePlayGameStandardController controller, GameState gameState) {
        super(primaryStage, controller, gameState);
        scenePlayGameSandbox = createScenePlayGameSandbox();

    }


    private Scene createScenePlayGameSandbox() {
        scenePlayGameSandbox = createScenePlayGame();
        laserGameSandbox = createSandboxBoard();
        BorderPane root = (BorderPane) scenePlayGameSandbox.getRoot();

        root.setCenter(laserGameSandbox);
        root.setTop(topPane());
        root.setBottom(bottomPane());
        root.setRight(rightPane());

        configureSizeOfWindow();
        System.out.println("Sandbox was made");
        primaryStage.show();

        return scenePlayGameSandbox;
    }

    private Canvas createSandboxBoard() {

        int pieceSize = 50;

        int actionsWidth = 200;
        int inventoryHeight = 200;
        int canvasWidth = width - actionsWidth;
        int canvasHeight = height - inventoryHeight;

        Canvas canvas = new Canvas(canvasWidth, canvasHeight); // Set width and height
        gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.LIGHTGRAY);
        gc.fillRect(50, 0, canvasWidth, canvasHeight); // Fill the entire canvas with red color

        Image pieceImage = new Image("file:src/Main/Resources/LaserPiece.png");
        ImageView imageView = new ImageView(pieceImage);

        // Allow the piece to be dragged onto the canvas
        imageView.setOnDragDetected(event -> {
            imageView.startFullDrag();
        });

        canvas.setOnDragOver(event -> {
            event.acceptTransferModes(TransferMode.COPY_OR_MOVE);
            event.consume();
        });

        canvas.setOnDragDropped(event -> {
            // this finds the pixels, could be useful for drawing the laser from the
            // laserpiece
            double x = event.getX() - (double) pieceSize / 2;
            double y = (event.getY() - (double) pieceSize / 2);
            System.out.println("x coord: " + x + "y coord: " + y);
            gc.drawImage(pieceImage,x, y, pieceSize, pieceSize);
            event.setDropCompleted(true);
            event.consume();
        });





        return canvas;
    }


    public Scene getScenePlayGameSandbox() {
        return scenePlayGameSandbox;
    }
}
