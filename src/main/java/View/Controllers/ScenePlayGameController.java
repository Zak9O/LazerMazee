package View.Controllers;

import Main.Board;
import Main.GameEngine;
import Main.GameModeResult;
import Main.Level.Level;
import Main.Level.PredefinedLevels;
import Main.Orientation;
import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;
import View.Views.ScenePlayGame;
import javafx.geometry.HPos;
import javafx.geometry.VPos;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ScenePlayGameController {
    private GameEngine gameEngine;
    private Board board;
    private Piece dragPiece;
    private Level level;

    private List<Piece> originalPiecesOnBoard;


    public ScenePlayGameController(Level level) {
        gameEngine = new GameEngine();
        gameEngine.setLevel(level);
        board = level.getInitialBoard();
        gameEngine.setConfiguration(board);
    }

    public List<Piece> getOriginalPiecesOnBoard() {
        return originalPiecesOnBoard;
    }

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
                imageView.setOnMouseClicked(event1 -> {
                    rotatePieceOnMouseClick(dragPiece, imageView);
                });

                 imageView.fitWidthProperty().bind(square.widthProperty().multiply(0.9));
                 imageView.fitHeightProperty().bind(square.heightProperty().multiply(0.9));
                 GridPane.setHalignment(imageView, HPos.CENTER);
                 GridPane.setValignment(imageView, VPos.CENTER);

                board.placePiece(dragPiece, finalRow, finalCol);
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
                    imageView.setImage(null);
                }
            });
        event.consume();
    }


    public void resetBoard(GridPane laserGameBoard) {
        List<Piece> currentPiecesOnBoard = board.getPiecesOnBoard();
        List<Piece> piecesFromInventory = new ArrayList<>(currentPiecesOnBoard);
        piecesFromInventory.removeAll(getOriginalPiecesOnBoard());

        List<Node> imagesToRemove = new ArrayList<>();
        List<Point> positionsToRemove = new ArrayList<>();

        for (Node node : laserGameBoard.getChildren()) {
            if (node instanceof ImageView) {
                int row = GridPane.getRowIndex(node);
                int col = GridPane.getColumnIndex(node);
                Piece piece = board.getPiece(col, row);
                if (piecesFromInventory.contains(piece)) {
                    positionsToRemove.add(new Point(col, row));
                    imagesToRemove.add(node);
                }
            }
        }

        laserGameBoard.getChildren().removeAll(imagesToRemove);

        for (Point position : positionsToRemove) {
            board.removePieceAt(position.y, position.x); // Adjusted row and column order
            // System.out.println(pieceToRemove + " was removed at row " + position.x + " col " + position.y);
        }


//        // TESTING
//        // Print out the added pieces
//        System.out.println("Added pieces:");
//        for (Piece piece : piecesFromInventory) {
//            System.out.println("Piece: " + piece);
//        }
//        System.out.println("Inventory after reset");
//        System.out.println(gameEngine.getLevel().getInventory());
//        System.out.println("Board after reset");
//        System.out.println(board.getPiecesOnBoard());
    }

    public void shootLaser(ActionEvent event) {
        GameModeResult result = gameEngine.checkLevel();
        System.out.println(board);
        System.out.println(result.laser);
    }


    public void rotatePieceOnMouseClick(Piece piece, ImageView imageView) {
        if (piece != null && piece.isRotatable()) {
            board.rotatePiece(piece, Orientation.Rotate90DegreesAntiClockWise(board.getOrientationOf(piece)));
            imageView.setRotate((imageView.getRotate() + 90) % 360);
            // System.out.println(board.getOrientationOf(piece));
        }
    }


    public void matchPictureWithPieceOrientation(ImageView imageView, Piece piece) {
        switch (board.getOrientationOf(piece)) {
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
        boolean isTargetMustBeHit = piece.isTarget();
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