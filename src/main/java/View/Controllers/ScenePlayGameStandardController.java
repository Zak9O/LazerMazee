package View.Controllers;

import Main.Boards.*;
import Main.GameEngine;
import Main.GameModeResult;
import Main.Level.Level;
import Main.Orientations.*;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;
import View.Views.ScenePlayGameStandard;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;

import Main.Point;
import java.util.ArrayList;
import java.util.List;

import static Main.Orientations.OrientationENUM.orientationToOrientationENUM;


public class ScenePlayGameStandardController {
    private GameEngine gameEngine;
    private StandardBoard board;
    private Piece dragPiece;
    private Level level;
    private List<Piece> originalPiecesOnBoard;

    private ScenePlayGameStandard scenePlayGameStandard;


    public ScenePlayGameStandardController(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        this.level = gameEngine.getLevel();
        board = level.getInitialBoard();
        gameEngine.setConfiguration(board);
    }

    public void setScenePlayGameStandard(ScenePlayGameStandard scenePlayGameStandard) {
        this.scenePlayGameStandard = scenePlayGameStandard;
    }

    public List<Piece> getOriginalPiecesOnBoard() {
        return originalPiecesOnBoard;
    }

    public void setOriginalPiecesOnBoard(List<Piece> originalPiecesOnBoard) {
        this.originalPiecesOnBoard = originalPiecesOnBoard;
    }

    public void handleInventoryDragAndDrop(Rectangle square, GridPane root) {
        square.setOnDragDropped(event -> {
            Dragboard db = event.getDragboard();
            boolean success = false;
            if (db.hasImage() && dragPiece != null) {
                int finalRow = GridPane.getRowIndex(square);
                int finalCol = GridPane.getColumnIndex(square);
                Piece piece = board.getPiece(finalCol, 4 - finalRow);
                if (piece == null) {
                    Piece pieceToPlace = dragPiece;
                    Image image = db.getImage();
                    ImageView imageView = new ImageView(image);
                    imageView.setOnMouseClicked(event1 -> {
                        rotatePieceOnMouseClick(pieceToPlace, imageView);
                    });

                    scenePlayGameStandard.setBorderForRotatablePiece(imageView);
                    scenePlayGameStandard.alignImageView(imageView);
                    scenePlayGameStandard.fitImagesToSquares(square, imageView);

                    board.placePiece(pieceToPlace, finalCol, 4 - finalRow);
                    System.out.println(board.getPositionOfPiece(pieceToPlace));
                    root.add(imageView, finalCol, finalRow);
                    success = true;
                }
            }
            event.setDropCompleted(success);
            event.consume();
        });

        square.setOnDragOver(event -> {
            if (event.getGestureSource() != null && event.getDragboard().hasImage()) {
                event.acceptTransferModes(TransferMode.MOVE);
            }
            event.consume();
        });
    }


    public void pieceMoveFromInventory(ImageView imageView, MouseEvent event, int finalI) {
        Dragboard db = imageView.startDragAndDrop(TransferMode.MOVE);
        ClipboardContent content = new ClipboardContent();
        content.putImage(imageView.getImage());
        db.setContent(content);
        dragPiece = gameEngine.getLevel().getInventory().get(finalI);
        imageView.setOnDragDone(event1 -> {
            if (event1.getTransferMode() == TransferMode.MOVE) {
                imageView.setImage(null);
            }
        });
        event.consume();
    }


    public void resetBoard(StackPane laserGameBoard) {
        List<Piece> currentPiecesOnBoard = board.getPiecesOnBoard();
        List<Piece> piecesFromInventory = new ArrayList<>(currentPiecesOnBoard);
        piecesFromInventory.removeAll(getOriginalPiecesOnBoard());

        List<Node> imagesToRemove = new ArrayList<>();
        List<Point> piecesToRemove = new ArrayList<>();

        GridPane pane = null;
        for (Node node1 : laserGameBoard.getChildren()) {
            if (node1 instanceof GridPane) {
                pane = (GridPane) node1;
                for (Node node : ((GridPane) node1).getChildren()) {
                    if (node instanceof ImageView) {
                        int row = GridPane.getRowIndex(node);
                        int col = GridPane.getColumnIndex(node);
                        Piece piece = board.getPiece(col, 4 - row);
                        if (piecesFromInventory.contains(piece)) {
                            piecesToRemove.add(new Point(col, row));
                            imagesToRemove.add(node);
                        }
                    }
                }
            }
        }

        pane.getChildren().removeAll(imagesToRemove);

        for (Point position : piecesToRemove) {
            board.removePieceAt(position.x, 4 - position.y);
        }
    }


    public GameModeResult shootLaser() {
        return gameEngine.checkLevel();
    }


        public void rotatePieceOnMouseClick(Piece piece, ImageView imageView) {
        if (piece != null && piece.getIsRotatable()) {
            board.rotatePiece(piece, Orientation.Rotate90DegreesAntiClockWise(board.getOrientationOf(piece)));
            imageView.setRotate((imageView.getRotate() - 90) % 360);
        }
    }


    public void matchPictureWithPieceOrientation(ImageView imageView, Piece piece) {

        Orientation orientation = board.getOrientationOf(piece);

        switch (orientationToOrientationENUM(orientation)) {
            case LEFT:
                imageView.setRotate((imageView.getRotate() + 90) % 360);
                break;
            case UP:
                imageView.setRotate((imageView.getRotate() + 180) % 360);
                break;
            case RIGHT:
                imageView.setRotate((imageView.getRotate() - 90) % 360);
                break;
            default:
                imageView.setRotate(imageView.getRotate());
                break;
        }
    }


    public boolean isThereAPieceAt(int row, int col) {
        return board.getPiece(row, col) != null;
    }

    public boolean isTargetMustBeHit(TargetAndMirror piece) {
        boolean isTargetMustBeHit = piece.getIsTarget();
        return isTargetMustBeHit;
    }

    public boolean isATargetAndMirrorPiece(Piece piece) {
        return piece instanceof TargetAndMirror;
    }

    public Board getBoard() {
        return board;
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }
}