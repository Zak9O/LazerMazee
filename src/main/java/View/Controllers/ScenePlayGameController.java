package View.Controllers;

import Main.Board;
import Main.GameEngine;
import Main.Level.Level;
import Main.Level.PredefinedLevels;
import Main.Orientation;
import Main.Pieces.Piece;
import javafx.scene.Node;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.*;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class ScenePlayGameController {
    private GameEngine gameEngine;
    private Board board;
    private Piece dragPiece;
    private Level level;

    private Level levelReset;


    public ScenePlayGameController(Level level, Level levelReset) {
        this.levelReset = levelReset;
        gameEngine = new GameEngine();
        gameEngine.setLevel(level);
        board = level.getInitialBoard();
    }

    public void pieceDroppedOnSquare(DragEvent event, int finalRow, int finalCol, Rectangle square, GridPane root) {
        Dragboard db = event.getDragboard();
        boolean success = false;
        if (db.hasImage() && dragPiece != null) {
            Piece piece = board.getPiece(finalRow, finalCol);
            if (piece == null) {
                Image image = db.getImage();
                ImageView imageView = new ImageView(image);
                setBorderForRotatablePiece(imageView);
                imageView.setOnMouseClicked(event1 -> {
                    rotatePieceOnMouseClick(dragPiece, imageView);
                });
                imageView.setFitWidth(square.getWidth() * 0.9);
                imageView.setFitHeight(square.getHeight() * 0.9);
                board.placePiece(dragPiece, finalRow, finalCol);
                root.add(imageView, finalRow, finalCol);
                success = true;
            }
        }
        if  ( event.isDropCompleted() ) {
            gameEngine.getLevel().getInventory().remove(dragPiece);
        }
        event.setDropCompleted(success);
        event.consume();
    }

    public void removePiece(int row, int col, GridPane root) {
        for (Node node : root.getChildren()) {
            if (node instanceof ImageView && GridPane.getRowIndex(node) == row && GridPane.getColumnIndex(node) == col) {
                root.getChildren().remove(node);
                break;
            }
        }
    }

    public void pieceMoveFromInventory(ImageView imageView, MouseEvent event, int finalI) {
        Dragboard db = imageView.startDragAndDrop(TransferMode.MOVE);
        ClipboardContent content = new ClipboardContent();
        content.putImage(imageView.getImage());
        db.setContent(content);
        dragPiece = gameEngine.getLevel().getInventory().get(finalI);
        event.consume();
    }

    public void setBorderForRotatablePiece(ImageView imageView) {
        DropShadow borderEffect = new DropShadow();
        borderEffect.setColor(Color.BLUE);
        borderEffect.setWidth(20);
        borderEffect.setHeight(20);
        imageView.setEffect(borderEffect);
    }

    public boolean isThereAPieceAt(int row, int col) {
        return board.getPiece(row, col) != null;
    }

    public void rotatePieceOnMouseClick(Piece piece, ImageView imageView) {
        if (piece != null && piece.isRotatable()) {
            board.rotatePiece(piece, Orientation.Rotate90DegreesClockWise(board.getOrientationOf(piece)));
            imageView.setRotate((imageView.getRotate() + 90) % 360);
        }
    }


    public Board getBoard() {
        return board;
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }

    public void resetBoardState() {
        level = PredefinedLevels.createNewLevel(gameEngine.getLevelNumber());
        board = level.getInitialBoard();
    }

    public void returnPiecesToInventory() {
    }

    public Level getLevelReset() {
        return levelReset;
    }
}