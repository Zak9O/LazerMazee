package View.Controllers;


import Main.Board;
import Main.GameEngine;
import Main.Level.Level;
import Main.Orientation;
import Main.Pieces.Piece;
import javafx.scene.Node;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.*;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

public class PlayGameController {
    private GameEngine gameEngine;
    private final Board board;
    private Piece dragPiece;

    public PlayGameController(Level level) {
        gameEngine = new GameEngine();
        gameEngine.setLevel(level);
        board = gameEngine.getLevel().getInitialBoard();
    }

    public void pieceDroppedOnSquare(DragEvent event, int finalRow, int finalCol, javafx.scene.shape.Rectangle square, GridPane root) {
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
        event.setDropCompleted(success);
        event.consume();
    }

    public void movePiece(int fromRow, int fromCol, int toRow, int toCol) {
        // Get the piece from its current location
        Piece piece = board.getPiece(fromRow, fromCol);

        if (piece != null) {
            // Remove the piece from its current location
            board.removePiece(fromRow, fromCol);

            // Place the piece in the new location
            board.placePiece(piece, toRow, toCol);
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

    public void setBorderForBoard(GridPane root) {
        DropShadow borderEffect = new DropShadow();
        borderEffect.setColor(Color.DARKGRAY);
        borderEffect.setWidth(100);
        borderEffect.setHeight(100);
        root.setEffect(borderEffect);
    }

    public boolean isThereAPieceAt(int row, int col) {
        return board.getPiece(row, col) != null;

    }

    public void rotatePieceOnMouseClick(Piece piece, ImageView imageView) {
        if ( piece != null && piece.isRotatable() ) {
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
