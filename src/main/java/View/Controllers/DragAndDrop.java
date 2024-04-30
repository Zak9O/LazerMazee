package View.Controllers;

import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class DragAndDrop {



    public static void DragAndDropEvent(Stage stage, GridPane root, Scene scene, ImageView imageView) {
            ImageView imageViewTarget = new ImageView();

            imageView.setOnDragDetected(new EventHandler <MouseEvent>() {
                public void handle(MouseEvent event) {

                    Dragboard db = imageView.startDragAndDrop(TransferMode.ANY);

                    ClipboardContent content = new ClipboardContent();
                    content.putImage(imageView.getImage());
                    db.setContent(content);

                    event.consume();
                }
            });

            imageView.setOnDragOver(new EventHandler <DragEvent>() {
                public void handle(DragEvent event) {
                    if (event.getGestureSource() != imageViewTarget &&
                            event.getDragboard().hasString()) {
                        event.acceptTransferModes(TransferMode.COPY_OR_MOVE);
                    }

                    event.consume();
                }
            });

            imageView.setOnDragEntered(new EventHandler <DragEvent>() {
                public void handle(DragEvent event) {
                    if (event.getGestureSource() != imageView &&
                            event.getDragboard().hasString()) {
                        imageViewTarget.setImage(imageView.getImage());
                    }

                    event.consume();
                }
            });

            imageViewTarget.setOnDragExited(new EventHandler <DragEvent>() {
                public void handle(DragEvent event) {
                    imageViewTarget.setImage(imageView.getImage());

                    event.consume();
                }
            });

            imageViewTarget.setOnDragDropped(new EventHandler <DragEvent>() {
                public void handle(DragEvent event) {
                    Dragboard db = event.getDragboard();
                    boolean success = false;
                    if (db.hasString()) {
                        imageViewTarget.setImage(db.getImage());
                        success = true;
                    }
                    event.setDropCompleted(success);

                    event.consume();
                }
            });

            imageView.setOnDragDone(new EventHandler <DragEvent>() {
                public void handle(DragEvent event) {
                    if (event.getTransferMode() == TransferMode.MOVE) {
                        imageView.setImage(new Image(""));
                    }

                    event.consume();
                }
            });

            root.getChildren().add(imageView);
            root.getChildren().add(imageViewTarget);
            stage.setScene(scene);
            stage.show();
        }

    }
