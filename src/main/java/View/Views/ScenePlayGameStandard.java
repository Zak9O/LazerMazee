package View.Views;

import Main.Pieces.*;
import View.Controllers.ScenePlayGameStandardController;
import View.GameState;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class ScenePlayGameStandard extends ScenePlayGame {

    private Scene scenePlayGameStandard;

    public ScenePlayGameStandard(Stage primaryStage, ScenePlayGameStandardController controller, GameState gameState) {
        super(primaryStage, controller, gameState);
        scenePlayGameStandard = createScenePlayGameStandard();
        updateBoard();
    }

    private Scene createScenePlayGameStandard() {
        scenePlayGameStandard = createScenePlayGame();
        laserGameBoard = createCenterPane();
        BorderPane root = (BorderPane) scenePlayGameStandard.getRoot();

        root.setCenter(laserGameBoard);
        root.setTop(topPane());
        root.setBottom(bottomPane());
        root.setRight(rightPane());
        configureSizeOfWindow();

        System.out.println("This shouldnt be made");
        primaryStage.show();

        return scenePlayGameStandard;
    }


    private GridPane createCenterPane() {
        GridPane root = new GridPane();
        final int size = 5;

        Rectangle[][] squares = new Rectangle[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                int adjustedCol = 4 - col;
                Rectangle square = new Rectangle();
                styleOfSquares(square);
                root.add(square, row, col);
                squares[row][col] = square;

                checkForDragAndDropFromInventory(row, 4-col, square, root);

                if (controller.isThereAPieceAt(row, adjustedCol)) {
                    Piece piece = controller.getBoard().getPiece(row, adjustedCol);
                    Image image = classToPNGPiecesFactory.pieceClassToPNG(piece.getClass());
                    ImageView imageView = new ImageView(image);

                    controller.matchPictureWithPieceOrientation(imageView, piece);

                    if (piece.isRotatable()) {
                        setBorderForRotatablePiece(imageView);
                        imageView.setOnMouseClicked(event -> {
                            controller.rotatePieceOnMouseClick(piece, imageView);
                        });
                    }

                    if (controller.isATargetAndMirrorPiece(piece)) {
                        boolean isTargetMustBeHit = controller.isTargetMustBeHit((TargetAndMirror) piece);
                        if (isTargetMustBeHit){
                            StackPane stackPane = makeIndicatorForTargetAndMirrorPieces(imageView);
                            alignStackPane(stackPane);
                            fitImagesToSquares(square, imageView);
                            root.add(stackPane, row, col);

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
        return root;
    }


}