package View.Controllers;

import Main.GameEngine;
import Main.Level.Level;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.ImageView;
import javafx.scene.input.DragEvent;
import javafx.scene.input.ScrollEvent;
import javafx.scene.input.TransferMode;

public class ScenePlayGameSandboxController extends ScenePlayGameStandardController {

    private GameEngine gameEngine;


    double initialX;
    double initialY;

    public ScenePlayGameSandboxController(GameEngine gameEngine) {
        super(gameEngine, LoadEnum.NEW);
        this.gameEngine = gameEngine;
    }


    public void handleImageDropOnCanvas(ImageView imageView, Canvas canvas) {
        imageView.setOnDragDetected(event -> {
            imageView.startFullDrag();
        });

        canvas.setOnDragOver(event -> {
            event.acceptTransferModes(TransferMode.COPY_OR_MOVE);
            event.consume();
        });
    }

    public void rotatePieceOnMouseScroll(ImageView imageView) {
        imageView.setOnScroll(scrollEvent -> {
            imageView.setRotate(imageView.getRotate() + scrollEvent.getDeltaY() * 0.2);
            System.out.println(imageView.getRotate());
        });

    }

    public void movePieceOnDragAndDrop(ImageView imageView) {
        imageView.setOnMousePressed(event -> {
            // Record the initial position of the mouse click in scene coordinates
            initialX = event.getSceneX();
            initialY = event.getSceneY();
            //System.out.println(initialX + ", " + initialY);
        });

        imageView.setOnMouseDragged(event -> {
            // Calculate the offset from the initial position
            double offsetX = event.getSceneX() - initialX;
            double offsetY = event.getSceneY() - initialY;

            // Update the initial position for the next drag event
            initialX = event.getSceneX();
            initialY = event.getSceneY();

            // Update the translate properties to move the ImageView
            double newTranslateX = imageView.getTranslateX() + offsetX;
            double newTranslateY = imageView.getTranslateY() + offsetY;

            // Ensure the ImageView does not move beyond the canvas boundaries
            if (newTranslateX >= -330 && newTranslateX <= 380) {
                imageView.setTranslateX(newTranslateX);
            }
            if (newTranslateY >= -280 && newTranslateY <= 280) {
                imageView.setTranslateY(newTranslateY);
            }
        });

        imageView.setOnMouseReleased(event -> {
            imageView.setX(event.getX());
            imageView.setY(event.getY());
        });
    }
}
