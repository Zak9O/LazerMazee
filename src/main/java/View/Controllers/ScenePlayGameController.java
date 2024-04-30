package View.Controllers;

import Main.Boards.*;
import Main.GameEngine;
import Main.GameModeResult;
import Main.Level.Level;
import Main.Orientations.Orientation;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;
import View.Views.StandardBoardUI;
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


public class ScenePlayGameController {
    private GameEngine gameEngine;
    private Board board;
    private Piece dragPiece;
    private Level level;
    private List<Piece> originalPiecesOnBoard;
    private boolean isStandardGame = true;

    private StandardBoardUI standardBoardUI;

    private boolean isOnlineGame = false;


    public ScenePlayGameController(GameEngine gameEngine, LoadEnum loadEnum) {
        this.gameEngine = gameEngine;
        this.level = new Level(gameEngine.getLevel().getInitialBoard(), gameEngine.getLevel().getInventory(), gameEngine.getLevel().getTargetsToHit(), gameEngine.getLevel().getDifficulty(), gameEngine.getLevel().getId());
        if (loadEnum == LoadEnum.LOADING) {
            board = gameEngine.getConfiguration();
        } else {
            //TODO OSCAR FIX SAVE
            // It was this
//            board = new StandardBoard((level.getInitialBoard().getBoard()));
            // not it is this
            board = level.getInitialBoard();
            gameEngine.setConfiguration(board);
            List<Piece> copiedInventory = new ArrayList<>(gameEngine.getLevel().getInventory());
            gameEngine.setInventory(copiedInventory);
        }
    }

    public ScenePlayGameController(GameEngine gameEngine, LoadEnum loadEnum, boolean isOnlineGame) {
        this.isOnlineGame = isOnlineGame;
        this.gameEngine = gameEngine;
        this.level = new Level(gameEngine.getLevel().getInitialBoard(), gameEngine.getLevel().getInventory(), gameEngine.getLevel().getTargetsToHit(), gameEngine.getLevel().getDifficulty(), gameEngine.getLevel().getId());
        if (loadEnum == LoadEnum.LOADING) {
            board = gameEngine.getConfiguration();
        } else {
            //TODO OSCAR FIX SAVE
            // It was this
//            board = new StandardBoard((level.getInitialBoard().getBoard()));
            // not it is this
            board = level.getInitialBoard();
            gameEngine.setConfiguration(board);
            List<Piece> copiedInventory = new ArrayList<>(gameEngine.getLevel().getInventory());
            gameEngine.setInventory(copiedInventory);
        }
    }

    public ScenePlayGameController(GameEngine gameEngine, boolean isStandardGame) {
        this.gameEngine = gameEngine;
        this.isStandardGame = isStandardGame;
        this.level = new Level(gameEngine.getLevel().getInitialBoard(), gameEngine.getLevel().getInventory(), gameEngine.getLevel().getTargetsToHit(), gameEngine.getLevel().getDifficulty(), gameEngine.getLevel().getId());
        this.board = level.getInitialBoard();
        gameEngine.setConfiguration(board);
    }

    public void setScenePlayGameStandard(StandardBoardUI standardBoardUI) {
        this.standardBoardUI = standardBoardUI;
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

                    standardBoardUI.setBorderForRotatablePiece(imageView);
                    standardBoardUI.alignImageView(imageView);
                    standardBoardUI.fitImagesToSquares(square, imageView);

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
                gameEngine.getInventory().set(finalI, null);

            }
        });
        event.consume();
    }


    public void resetBoard(StackPane laserGameBoard) {
        List<Piece> piecesFromInventory = new ArrayList<>(gameEngine.getLevel().getInventory());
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

        gameEngine.setInventory(piecesFromInventory);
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
        return piece.getIsTarget();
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

    public boolean isOnlineGame() {
        return isOnlineGame;
    }

    public void setOnlineGame(boolean onlineGame) {
        isOnlineGame = onlineGame;
    }

    public void rotatePieceSandbox(Piece piece, ImageView imageView) {
        imageView.setOnScroll(scrollEvent -> {
            board.rotatePiece(piece, new Orientation(scrollEvent.getDeltaY() * 0.15));
            imageView.setRotate((imageView.getRotate() - scrollEvent.getDeltaY() * 0.15));
        });
    }

    private double initialX;
    private double initialY;

    public void movePieceOnDragSandbox(Piece piece, ImageView imageView) {
        final double initX = board.getPositionOfPiece(piece).x;
        final double initY = board.getPositionOfPiece(piece).y;

        imageView.setOnMousePressed(event -> {
            initialX = event.getSceneX();
            initialY = event.getSceneY();

            initialX -= imageView.getTranslateX();
            initialY -= imageView.getTranslateY();
        });

        imageView.setOnMouseDragged(event -> {
            double offsetX = event.getSceneX() - initialX;
            double offsetY = event.getSceneY() - initialY;

            imageView.setTranslateX(offsetX);
            imageView.setTranslateY(offsetY);

        });

        imageView.setOnMouseReleased(event -> {
            double newTranslateX = imageView.getTranslateX() + initX;
            double newTranslateY = imageView.getTranslateY() - initY;
            double adjustedY = newTranslateY * -1;
            board.placePiece(piece, board.getOrientationOf(piece), newTranslateX, adjustedY);
        });
    }

    public void matchPictureWithPieceOrientationSandbox(ImageView imageView, Piece piece) {
        Orientation orientation = board.getOrientationOf(piece);
        imageView.setRotate((orientation.degrees - 90) % 360);
    }

    public boolean isStandardGame() {
        return isStandardGame;
    }
}