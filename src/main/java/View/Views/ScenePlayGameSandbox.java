package View.Views;

import Main.Pieces.Piece;
import Main.Pieces.classToPNGPiecesFactory;
import Main.Point;
import View.Controllers.ScenePlayGameController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


public class ScenePlayGameSandbox extends ScenePlayGame {

    private Scene scenePlayGameSandbox;
    private GraphicsContext gc;

    private ScenePlayGameController sandboxController;

    public ScenePlayGameSandbox(Stage primaryStage, ScenePlayGameController controller) {
        super(primaryStage, controller);
        sandboxController = controller;
        scenePlayGameSandbox = createScenePlayGameSandbox();
    }

    @Override
    protected double gridXToPixels(double x) {
        return x;
    }

    @Override
    protected double gridYToPixels(double y) {
        return 600 - y;
    }

    protected int getCanvasSizeX() {
        return 650;
    }

    protected int getCanvasSizeY() {
        return 600;
    }


    private Scene createScenePlayGameSandbox() {
        scenePlayGameSandbox = createScenePlayGame();
        laserGameBoard = createSandboxBoard();
        BorderPane root = (BorderPane) scenePlayGameSandbox.getRoot();

        root.setCenter(laserGameBoard);
        root.setTop(topPane());
        root.setRight(rightPane());

        createFeatureAlert(new Alert(Alert.AlertType.INFORMATION));

        primaryStage.show();

        return scenePlayGameSandbox;
    }


    private void createFeatureAlert(Alert alert) {
        alert.setTitle("Warning");
        alert.setHeaderText("Early beta testing notice");
        alert.setContentText("Welcome to SandboxMode, currently this game mode is in an early beta, " +
                "which is shown in the somewhat present bugs. Please avoid placing pieces outside the " +
                "board or on-top of other pieces. In case of unexpected actions, please press the return button " +
                "and retry the level");
        alert.showAndWait();
    }


    @Override
    protected HBox bottomPane() {
        //Prevents inventory from showing
        return null;
    }

    @Override
    protected VBox rightPane() {
        VBox actions = new VBox();

        Button shootLaser = getShootLaser();

        actions.setAlignment(Pos.CENTER);
        actions.getChildren().add(shootLaser);
        return actions;
    }


    private StackPane createSandboxBoard() {
        final int pieceSize = 100;

        int canvasWidth = getCanvasSizeX();
        int canvasHeight = getCanvasSizeY();

        Canvas canvas = new Canvas(canvasWidth, canvasHeight);
        gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvasWidth, canvasHeight);

        laserGameBoard.getChildren().add(canvas);
        laserGameBoard.setAlignment(Pos.BOTTOM_LEFT);
        laserGameBoard.setPrefSize(canvasWidth, canvasHeight);
        Pane pane = new Pane();
        pane.setPrefSize(canvasWidth, canvasHeight);
        laserGameBoard.getChildren().add(pane);

        for (Piece piece : controller.getBoard().getPiecesOnBoard()) {
            Point coord = controller.getBoard().getPositionOfPiece(piece);

            Image image = classToPNGPiecesFactory.pieceClassToPNG(piece.getClass());
            ImageView imageView = new ImageView(image);

            imageView.setFitWidth(pieceSize);
            imageView.setFitHeight(pieceSize);
            imageView.setLayoutX(coord.x - (double) pieceSize / 2);
            imageView.setLayoutY(canvasHeight - coord.y - (double) pieceSize / 2);

            pane.getChildren().add(imageView);

            controller.movePieceOnDragSandbox(piece, imageView);
            controller.matchPictureWithPieceOrientation(imageView, piece);
            controller.rotatePieceSandbox(piece, imageView);
        }

        setBorderForCanvas(canvas);

        return laserGameBoard;
    }


    public void setBorderForCanvas(Canvas canvas) {
        DropShadow borderEffect = new DropShadow();
        borderEffect.setColor(Color.BLACK);
        borderEffect.setWidth(30);
        borderEffect.setHeight(30);
        canvas.setEffect(borderEffect);
    }


    public Scene getScenePlayGameSandbox() {
        return scenePlayGameSandbox;
    }
}
