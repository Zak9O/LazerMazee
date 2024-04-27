package View.Views;

import Main.Pieces.*;
import View.Controllers.CustomBackgrounds;
import View.Controllers.ScenePlayGameStandardController;
import View.GameState;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;



public class ScenePlayGameStandard extends ScenePlayGame {

    private Scene scenePlayGameStandard;

    public ScenePlayGameStandard(Stage primaryStage, ScenePlayGameStandardController controller) {
        super(primaryStage, controller);
        scenePlayGameStandard = createScenePlayGameStandard();
    }

    private Scene createScenePlayGameStandard() {

        scenePlayGameStandard = createScenePlayGame();
        laserGameBoard = createCenterPane();

        BorderPane root = (BorderPane) scenePlayGameStandard.getRoot();

        controller.setScenePlayGameStandard(this);

        root.setCenter(laserGameBoard);
        root.setTop(topPane());
        root.setBottom(bottomPane());
        root.setRight(rightPane());
        configureSizeOfWindow();

        primaryStage.show();

        return scenePlayGameStandard;
    }


    private StackPane createCenterPane() {
        GridPane root = new GridPane();
        final int size = 5;

        StackPane stackPane = new StackPane();
        stackPane.getChildren().add(root);
        stackPane.setPrefSize(650, 650);

        Rectangle[][] squares = new Rectangle[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                int adjustedCol = 4 - col;
                Rectangle square = new Rectangle();
                styleOfSquaresOnBoard(square);
                root.add(square, row, col);
                squares[row][col] = square;
                square.setWidth(100);
                square.setHeight(100);

                checkForDragAndDropFromInventory(row, 4-col, square, root);

                if (controller.isThereAPieceAt(row, adjustedCol)) {
                    Piece piece = controller.getBoard().getPiece(row, adjustedCol);
                    Image image = classToPNGPiecesFactory.pieceClassToPNG(piece.getClass());
                    ImageView imageView = new ImageView(image);

                    controller.matchPictureWithPieceOrientation(imageView, piece);

                    if (piece.getIsRotatable()) {
                        setBorderForRotatablePiece(imageView);
                        imageView.setOnMouseClicked(event -> {
                            controller.rotatePieceOnMouseClick(piece, imageView);
                        });
                    }

                    if (controller.isATargetAndMirrorPiece(piece)) {
                        boolean isTargetMustBeHit = controller.isTargetMustBeHit((TargetAndMirror) piece);
                        if (isTargetMustBeHit){
                            StackPane stackpanes = makeIndicatorForTargetAndMirrorPieces(imageView);
                            alignStackPane(stackpanes);
                            fitImagesToSquares(square, imageView);
                            root.add(stackpanes, row, col);

                        } else {
                            alignImageView(imageView);
                            fitImagesToSquares(square, imageView);
                            root.add(imageView, row, col);
                        }

                    } else {
                        alignImageView(imageView);
                        fitImagesToSquares(square, imageView);
                        root.add(imageView, row, col);
                    }
                }
            }
        }

        return stackPane;
    }


    private static StackPane makeIndicatorForTargetAndMirrorPieces(ImageView imageView) {
        StackPane stackPane = new StackPane();
        Circle redDot = new Circle(10);
        Circle whiteDot = new Circle(5);
        redDot.setFill(Color.RED);
        whiteDot.setFill(Color.WHITE);
        stackPane.getChildren().addAll(imageView, redDot, whiteDot);
        return stackPane;
    }

    public void fitImagesToSquares(Rectangle square, ImageView imageView) {
        imageView.fitWidthProperty().bind(square.widthProperty().multiply(0.9));
        imageView.fitHeightProperty().bind(square.heightProperty().multiply(0.9));
    }

    public void alignImageView(ImageView imageView) {
        GridPane.setHalignment(imageView, HPos.CENTER);
        GridPane.setValignment(imageView, VPos.CENTER);
    }

    private void alignStackPane(StackPane stackPane) {
        GridPane.setHalignment(stackPane, HPos.CENTER);
        GridPane.setValignment(stackPane, VPos.CENTER);
    }


    private static void styleOfSquaresOnBoard(Rectangle square) {
        square.setFill(Color.WHITE);
        square.setStroke(Color.LIGHTGRAY);
        square.setStrokeWidth(4);
        square.setEffect(new DropShadow(10, Color.BLACK));
    }
}