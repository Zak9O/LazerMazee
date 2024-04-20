package View.Controllers;

import Main.Board;
import Main.GameEngine;
import Main.Level.Level;
import Main.Level.PredefinedLevels;
import Main.Orientation;
import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;
import javafx.scene.Node;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.*;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.List;

public class ScenePlayGameController {
    private GameEngine gameEngine;
    private Board board;
    private Piece dragPiece;
    private Level level;
    private Level levelReset;

    private List<Piece> originalPiecesOnBoard;


    public ScenePlayGameController(Level level, Level levelReset) {
        this.levelReset = levelReset;
        gameEngine = new GameEngine();
        gameEngine.setLevel(level);
        board = level.getInitialBoard();
    }

    public List<Piece> getOriginalPiecesOnBoard() {
        return originalPiecesOnBoard;
    }

    // Method to set the original pieces on the board
    public void setOriginalPiecesOnBoard(List<Piece> originalPiecesOnBoard) {
        this.originalPiecesOnBoard = originalPiecesOnBoard;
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
                System.out.println(dragPiece + "was PLACED");
                System.out.println(dragPiece + "was placed at row "+finalRow +" col " + finalCol);
                root.add(imageView, finalRow, finalCol);
                success = true;
            }
        }
        event.setDropCompleted(success);
        event.consume();
    }

    public void pieceMoveFromInventory(ImageView imageView, MouseEvent event, int finalI) {
        Dragboard db = imageView.startDragAndDrop(TransferMode.MOVE);
        ClipboardContent content = new ClipboardContent();
        content.putImage(imageView.getImage());
        db.setContent(content);
        dragPiece = gameEngine.getLevel().getInventory().get(finalI);

            imageView.setOnDragDone(event2 -> {
                if (event2.getTransferMode() == TransferMode.MOVE) {
                    imageView.setImage(null); // Remove the image
                }
            });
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
}