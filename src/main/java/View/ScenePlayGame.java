package View;

import Controllers.*;
import Model.Campaign.Campaign;
import Model.GameEngine.GameModeResult;
import Model.GameEngine.GameModeStatusCode;
import Model.GameEngine.GameModes;
import Model.Models.Player;
import Model.Multiplayer.OnlineGameController;
import Model.Pieces.*;
import Model.Verifier.Laser;
import Model.Verifier.LaserFragment;
import java.util.List;
import java.util.Optional;
import javafx.animation.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class ScenePlayGame {
  protected static final int width = 1000;
  protected static final int height = 800;
  protected Stage primaryStage;
  protected Scene scenePlayGame;
  protected StackPane laserGameBoard;
  protected StackPane laserGameSandbox;
  protected ScenePlayGameController controller;
  private Laser laser;
  private Canvas laserCanvas;

  private AnchorPane levelChoose;

  public ScenePlayGame(Stage primaryStage, ScenePlayGameController controller) {
    this.primaryStage = primaryStage;
    this.controller = controller;
    this.laserGameBoard = new StackPane();
    this.laserGameSandbox = new StackPane();

    setPlayer(PlayerState.getInstanceOfPlayer());
    scenePlayGame = createScenePlayGame();
    controller.setOriginalPiecesOnBoard(
        controller.getGameEngine().getLevel().getInitialBoard().getPiecesOnBoard());
  }

  protected static InfoLabel createTimer() {
    long startTime = System.nanoTime();
    InfoLabel elapsedTimeLabel = new InfoLabel("", Color.BLACK, 190, 49);
    AnimationTimer timer =
        new AnimationTimer() {
          @Override
          public void handle(long now) {
            double elapsedTimeSeconds = (now - startTime) / 1000000000.0;
            elapsedTimeLabel.setText(String.format("%.2f seconds", elapsedTimeSeconds));
            if (elapsedTimeSeconds > 60) {
              elapsedTimeLabel.setTextFill(Color.RED);
            }
          }
        };
    timer.start();

    return elapsedTimeLabel;
  }

  protected Scene createScenePlayGame() {

    BorderPane root = new BorderPane();
    scenePlayGame = new Scene(root, width, height);
    primaryStage.setScene(scenePlayGame);

    root.setOnMouseClicked(event -> removeLaser());

    HBox cards = bottomPane();
    HBox info = topPane();
    VBox actions = rightPane();

    root.setTop(info);
    root.setCenter(laserGameBoard);
    root.setBottom(cards);
    root.setRight(actions);

    root.setBackground(
        CustomBackgrounds.createPlayGameBackground("backgrounds/nightMountains.png"));
    configureSizeOfWindow();

    primaryStage.show();

    return scenePlayGame;
  }

  protected void removeLaser() {
    if (laserCanvas != null) {
      laserGameBoard.getChildren().remove(laserCanvas);
    }
    laserCanvas = null;
  }

  protected void configureSizeOfWindow() {
    laserGameBoard.setMaxHeight(400);
    laserGameBoard.setMaxWidth(400);
    primaryStage.setMinWidth(width);
    primaryStage.setMinHeight(height);
  }

  public void setBorderForRotatablePiece(ImageView imageView) {
    DropShadow borderEffect = new DropShadow();
    borderEffect.setColor(Color.BLUE);
    borderEffect.setWidth(30);
    borderEffect.setHeight(30);
    imageView.setEffect(borderEffect);
  }

  protected HBox topPane() {
    HBox hb = new HBox();

    Button backButton = createReturnButton();
    backButton.setMinWidth(70); // Set the minimum width of the button

    Label levelLabel = createLevelInfo();

    Label targetsToBeHitLabel = createTargetsInfo();

    Label elapsedTimeLabel = createTimer();

    hb.setAlignment(Pos.CENTER);
    hb.getChildren().addAll(backButton, levelLabel, targetsToBeHitLabel, elapsedTimeLabel);
    hb.setSpacing(30); // Increase the spacing between the elements
    hb.setPadding(new Insets(20, 20, 20, 20)); // Increase the padding around the edges
    Color originalColor = Color.LIGHTGRAY;
    double opacity =
        0.5; // Set your desired opacity here, between 0.0 (transparent) and 1.0 (opaque)
    Color colorWithOpacity = originalColor.deriveColor(0, 1, 1, opacity);
    hb.setBackground(
        new Background(
            new BackgroundFill(colorWithOpacity, new CornerRadii(10), new Insets(10, 10, 10, 10))));

    return hb;
  }

  protected InfoLabel createTargetsInfo() {
    int targetsToBeHitNum = controller.getGameEngine().getLevel().getTargetsToHit();
    String targetsString = "Targets to hit: " + targetsToBeHitNum;
    InfoLabel targetsToBeHitLabel = new InfoLabel(targetsString);
    targetsToBeHitLabel.setLabelFont(40);

    return targetsToBeHitLabel;
  }

  protected InfoLabel createLevelInfo() {
    int levelNum = controller.getGameEngine().getLevel().getId();
    // Bonus levels have id > 20, but should be offset to match title
    if (levelNum > 20) levelNum = levelNum - 20;
    String levelString = "LEVEL " + levelNum;
    InfoLabel levelLabel = new InfoLabel(levelString, Color.BLACK);
    levelLabel.setLabelFont(45);
    return levelLabel;
  }

  protected LaserGameButtons createReturnButton() {
    LaserGameButtons backButton = new LaserGameButtons();
    backButton.setOnAction(
        event -> {
          if (controller.isOnlineGame()) {
            levelChoose =
                new LevelChoosePane(
                    primaryStage, new SceneLevelChooseController(controller.getGameEngine()));
            var onlineGameController = OnlineGameController.getInstance();
            onlineGameController.stop();
          } else {
            levelChoose =
                new LevelChoosePane(
                    primaryStage, new SceneLevelChooseController(controller.getGameEngine()));
          }
          if (controller.isStandardGame()) controller.resetBoard(laserGameBoard);
          primaryStage.getScene().setRoot(levelChoose);
        });
    return backButton;
  }

  protected HBox bottomPane() {
    HBox inventory = new HBox();
    double maxHeight = 75.0;
    double maxWidth = 75.0;

    for (int i = 0; i < controller.getGameEngine().getInventory().size(); i++) {
      Piece piece = controller.getGameEngine().getInventory().get(i);
      if (piece != null) {
        ImageView imageView =
            new ImageView(classToPNGPiecesFactory.pieceClassToPNG(piece.getClass()));

        imageView.setFitHeight(maxHeight);
        imageView.setFitWidth(maxWidth);

        int finalI = i;
        imageView.setOnDragDetected(
            event -> controller.pieceMoveFromInventory(imageView, event, finalI));

        inventory.getChildren().add(imageView);
      }
    }

    inventory.setAlignment(Pos.CENTER);
    BorderPane.setMargin(inventory, new Insets(10, 0, 10, 0));
    return inventory;
  }

  protected VBox rightPane() {
    VBox actions = new VBox();

    LaserGameComboBoxes saveGameButton = saveGame();
    VBox.setMargin(saveGameButton, new Insets(20));

    // Prevents bonus levels from being able to be saved
    if (controller.getGameEngine().getLevel().getId() < 20)
      actions.getChildren().add(saveGameButton);

    Button returnToInventory = returnPiecesToInventory();

    Button shootLaser = getShootLaser();
    VBox.setMargin(shootLaser, new Insets(20));

    InfoLabel currentLivesLabel = currentLivesIfCampaignMode();
    VBox.setMargin(currentLivesLabel, new Insets(20));

    actions.setAlignment(Pos.CENTER);
    actions.getChildren().addAll(returnToInventory, shootLaser, currentLivesLabel);

    BorderPane.setMargin(actions, new Insets(0, 10, 0, 0));

    return actions;
  }

  protected LaserGameComboBoxes saveGame() {
    AlertsLaserMaze dataAlert = new AlertsLaserMaze(Alert.AlertType.CONFIRMATION);
    ImageView dataAlertImage = new ImageView("backgrounds/goblinLaserMaze.png");
    dataAlert.scaleAlertImages(dataAlertImage, 200, 200);

    ObservableList<String> options =
        FXCollections.observableArrayList("Slot1", "Slot2", "Slot3", "Slot4");
    InfoLabel saveGame = new InfoLabel("Save Game");
    LaserGameComboBoxes saves = new LaserGameComboBoxes(saveGame.getText());
    saves.setItems(options);

    saves.setOnAction(
        event -> {
          String selectedSave = (String) saves.getValue();
          if (selectedSave != null) {
            controller.getGameEngine().setConfiguration(controller.getBoard());
            controller.getGameEngine().saveData(selectedSave);
            dataAlert.setGraphic(dataAlertImage);
            dataAlert.setTitle("Game Stashed");
            dataAlert.setHeaderText("Game saved, you can return anytime!");
            dataAlert.setContentText(
                "Data saved, you little goblin! Tap 'OK' to keep going, or hit 'Cancel' to crawl back to the Game Menu!");
            Optional<ButtonType> result = dataAlert.showAndWait();
            ButtonType button = result.orElse(ButtonType.CLOSE);
            if (button == ButtonType.CANCEL) {
              this.primaryStage
                  .getScene()
                  .setRoot(
                      new LevelChoosePane(
                          primaryStage,
                          new SceneLevelChooseController(controller.getGameEngine())));
            } else {
              controller.resetBoard(laserGameBoard);
              this.primaryStage.setScene(
                  new StandardBoardUI(
                          primaryStage,
                          new ScenePlayGameController(controller.getGameEngine(), LoadEnum.NEW))
                      .getScenePlayGame());
            }
          }
        });
    return saves;
  }

  protected InfoLabel currentLivesIfCampaignMode() {
    Campaign campaign = controller.getGameEngine().getCampaign();
    InfoLabel livesLabel;
    if (controller.getGameEngine().getGameMode() == GameModes.CampaignMode) {
      int currentLives = campaign.getLives();
      livesLabel = new InfoLabel("Lives: " + currentLives, Color.BLACK, 190, 49);
      livesLabel.setLabelFont(40);
      if (currentLives == 1) {
        livesLabel.setTextFill(Color.RED);
      }
      livesLabel.setBackGroundForLabel(190, 49);
      return livesLabel;
    } else {
      return new InfoLabel("");
    }
  }

  protected LaserGameButtons getShootLaser() {
    LaserGameButtons shootLaser = new LaserGameButtons("Shoot laser!");
    shootLaser.setOnAction(
        event -> {
          GameSounds.playLaserSound();
          if (laserCanvas != null) {
            laserGameBoard.getChildren().remove(laserCanvas);
          }

          GameModeResult result = controller.shootLaser();
          laser = result.laser;
          GameModeStatusCode gameModeStatusCode = result.statusCode;
          drawLaserFragment();
          currentLivesIfCampaignMode();

          AlertsLaserMaze alertsLaserMaze = new AlertsLaserMaze(Alert.AlertType.CONFIRMATION);
          alertsLaserMaze.actionBasedOnGameModeResult(
              gameModeStatusCode, controller, laserGameBoard, primaryStage);
        });

    VBox.setMargin(shootLaser, new Insets(20));
    return shootLaser;
  }

  protected LaserGameButtons returnPiecesToInventory() {
    LaserGameButtons returnToInventory = new LaserGameButtons("Return pieces!");
    returnToInventory.setButtonFont(28);
    returnToInventory.setOnAction(
        event -> {
          controller.resetBoard(laserGameBoard);

          HBox inventory = bottomPane();
          BorderPane root = (BorderPane) scenePlayGame.getRoot();
          root.setBottom(inventory);
        });
    VBox.setMargin(returnToInventory, new Insets(20));
    return returnToInventory;
  }

  protected double gridXToPixels(double x) {
    return (50 + 100 * x);
  }

  protected double gridYToPixels(double y) {
    return 500 - (50 + 100 * y);
  }

  private void drawLaserFragment() {
    if (laser == null) return;
    laserCanvas = new Canvas(getCanvasSizeX(), getCanvasSizeY());
    laserCanvas.setOpacity(1);
    laserGameBoard.getChildren().addAll(laserCanvas);
    StackPane.setAlignment(laserCanvas, Pos.TOP_LEFT);
    var ctx = laserCanvas.getGraphicsContext2D();
    ctx.setStroke(Color.RED);
    ctx.setLineWidth(5);

    int step = 1;
    while (true) {
      boolean drawnTo = false;
      for (LaserFragment fragment : laser.getFragments()) {
        int stepStart = fragment.getDrawnAtTimeStep();
        List<Double> trace = fragment.getTrace();
        int index = (step - stepStart) * 2;
        double x0, y0, x1, y1;
        try {
          x0 = trace.get(index - 2);
          y0 = trace.get(index - 1);
          x1 = trace.get(index);
          y1 = trace.get(index + 1);
        } catch (IndexOutOfBoundsException e) {
          continue;
        }
        ctx.strokeLine(gridXToPixels(x0), gridYToPixels(y0), gridXToPixels(x1), gridYToPixels(y1));
        drawnTo = true;
      }
      if (!drawnTo) break;
      step++;
      primaryStage.show();
    }
  }

  protected int getCanvasSizeY() {
    return 500;
  }

  protected int getCanvasSizeX() {
    return 500;
  }

  public Scene getScenePlayGame() {
    return scenePlayGame;
  }

  public void setPlayer(Player player) {}
}
