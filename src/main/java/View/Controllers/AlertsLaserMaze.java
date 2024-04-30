package View.Controllers;

import Main.GameModeStatusCode;
import Main.Multiplayer.OnlineGameController;
import View.Views.LevelChoosePane;
import View.Views.SceneStartPane;
import View.Views.StandardBoardUI;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class AlertsLaserMaze extends Alert {

  public AlertsLaserMaze(AlertType alertType) {
    super(alertType);
  }

  private void createAlert(Alert.AlertType alertType, String contentText, ImageView graphic) {
    Alert alert = new Alert(alertType);
    alert.setContentText(contentText);
    alert.setGraphic(graphic);
    alert.showAndWait();
  }

  public void scaleAlertImages(ImageView imageView, double width, double height) {
    imageView.setFitWidth(width); // set the desired width
    imageView.setFitHeight(height); // set the desired height
    imageView.setPreserveRatio(true); // preserve the aspect ratio
  }

  private ImageView createAndScaleImage(String imagePath, double width, double height) {
    ImageView imageView = new ImageView(imagePath);
    scaleAlertImages(imageView, width, height);
    return imageView;
  }

  public void loserAlert(String winnerName) {
    ImageView imageAlertSad = createAndScaleImage("AlertImages/goblin_sad.jpeg", 200, 200);
    String okAndCancelAlertMessage =
        "Press OK to return to the main menu. Press Cancel to try again.";
    String contentText = "Oh no you lost to: " + winnerName + " " + okAndCancelAlertMessage;
    createAlert(Alert.AlertType.INFORMATION, contentText, imageAlertSad);
  }

  public void winnerAlert(String winnerName) {
    ImageView imageAlertSmiling = createAndScaleImage("AlertImages/goblin_smiling.jpeg", 200, 200);
    String okAlertMessage = "Press OK to return to the main menu";
    String contentText =
        "Congratulations " + winnerName + " you won against all your rivals!!! " + okAlertMessage;
    createAlert(Alert.AlertType.INFORMATION, contentText, imageAlertSmiling);
  }

  public void actionBasedOnGameModeResult(
      GameModeStatusCode gameModeStatusCode,
      ScenePlayGameController controller,
      StackPane laserGameBoard,
      Stage primaryStage) {
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    Alert alertRandom = new Alert(Alert.AlertType.CONFIRMATION);

    ImageView imageAlertMad = new ImageView("AlertImages/goblin_mad.jpeg");
    ImageView imageAlertSad = new ImageView("AlertImages/goblin_sad.jpeg");
    ImageView imageAlertSmiling = new ImageView("AlertImages/goblin_smiling.jpeg");
    ImageView imageAlertFlex = new ImageView("AlertImages/goblin_flex.jpeg");
    ImageView imageAlertEasterEgg = new ImageView("AlertImages/goblin_easteregg.jpeg");

    scaleAlertImages(imageAlertSmiling, 200, 200);
    scaleAlertImages(imageAlertSad, 200, 200);
    scaleAlertImages(imageAlertMad, 200, 200);
    scaleAlertImages(imageAlertFlex, 200, 200);
    scaleAlertImages(imageAlertEasterEgg, 200, 200);

    setAlertText(alert, gameModeStatusCode, controller);
    setAlertText(alertRandom, gameModeStatusCode, controller);

    String okAlertMessage = "Press OK to return to the main menu";
    String okAndCancelAlertMessage =
        "Press OK to return to the main menu. Press Cancel to try again.";

    if (gameModeStatusCode == GameModeStatusCode.CampaignModeFailed) {
      alert.setContentText(
          "Goblin zap! The campaign is over, but not for long! Time to reconfigure those mirrors and give it another shot! "
              + okAlertMessage);
      alert.setGraphic(imageAlertSad);
      alert.showAndWait();
      primaryStage
          .getScene()
          .setRoot(
              new SceneStartPane(primaryStage, new SceneStartController()).getAnchorPaneRoot());
    } else if (gameModeStatusCode == GameModeStatusCode.RandomLevelFailed) {
      alert.setContentText(
          "Goblin oops! The laser missed its mark. Maybe the mirrors were playing tricks? Don't worry, goblins always find a way! "
              + okAlertMessage);
      alert.setGraphic(imageAlertSad);

      Optional<ButtonType> result = alert.showAndWait();
      ButtonType button = result.orElse(ButtonType.CLOSE);

      if (button == ButtonType.OK) {
        controller.resetBoard(laserGameBoard);
        primaryStage.setScene(
            new StandardBoardUI(
                    primaryStage,
                    new ScenePlayGameController(controller.getGameEngine(), LoadEnum.NEW))
                .getScenePlayGame());
      }

    } else if (gameModeStatusCode == GameModeStatusCode.SpecificLevelFailed) {
      alert.setContentText(
          "Goblin blunder! The mirrors didn't line up this time. Don't give up! Goblins know a thing or two about reflection! "
              + okAndCancelAlertMessage);
      alert.setGraphic(imageAlertSad);

      Optional<ButtonType> result = alertRandom.showAndWait();
      ButtonType button = result.orElse(ButtonType.CLOSE);

      if (button == ButtonType.OK) {
        primaryStage
            .getScene()
            .setRoot(
                new LevelChoosePane(
                    primaryStage, new SceneLevelChooseController(controller.getGameEngine())));
      } else {
        controller.resetBoard(laserGameBoard);
        primaryStage.setScene(
            new StandardBoardUI(
                    primaryStage,
                    new ScenePlayGameController(controller.getGameEngine(), LoadEnum.NEW))
                .getScenePlayGame());
      }

    } else if ((gameModeStatusCode == GameModeStatusCode.RandomLevelCompleted)
        && (controller.isOnlineGame())) {

      var onlineGameController = OnlineGameController.getInstance();
      onlineGameController.endGame(PlayerState.getInstanceOfPlayer());

    } else if (gameModeStatusCode == GameModeStatusCode.RandomLevelCompleted) {
      alert.setContentText(
          "Goblin gleam! You bounced that laser just right! The target is toast! "
              + okAlertMessage);
      alert.setGraphic(imageAlertSmiling);
      alert.showAndWait();

      primaryStage
          .getScene()
          .setRoot(
              new LevelChoosePane(
                  primaryStage, new SceneLevelChooseController(controller.getGameEngine())));
    } else if (gameModeStatusCode == GameModeStatusCode.SpecificLevelCompleted) {
      alert.setContentText(
          "Goblin flash! You nailed that level! The laser bounced just like a goblin with too much goblin juice! "
              + okAlertMessage);
      alert.setGraphic(imageAlertSmiling);
      alert.showAndWait();
      primaryStage
          .getScene()
          .setRoot(
              new LevelChoosePane(
                  primaryStage, new SceneLevelChooseController(controller.getGameEngine())));
    } else if (gameModeStatusCode == GameModeStatusCode.CampaignLevelSolved) {
      alert.setContentText(
          "Goblin shine! You aligned the mirrors perfectly! The laser hit its target! Goblins always find the perfect angle! Press OK to go to your next goblin adventure!");
      alert.setGraphic(imageAlertFlex);
      alert.showAndWait();
      primaryStage.setScene(
          new StandardBoardUI(
                  primaryStage,
                  new ScenePlayGameController(controller.getGameEngine(), LoadEnum.NEW))
              .getScenePlayGame());
    } else if (gameModeStatusCode == GameModeStatusCode.CampaignLevelFailed) {
      alert.setContentText(
          "Goblin glare! That level was tricky. The laser didn't quite hit the spot. Goblins never back down! You lost a life, ouch. Try again!");
      alert.setGraphic(imageAlertMad);
      alert.showAndWait();
      controller.resetBoard(laserGameBoard);
      primaryStage.setScene(
          new StandardBoardUI(
                  primaryStage,
                  new ScenePlayGameController(controller.getGameEngine(), LoadEnum.NEW))
              .getScenePlayGame());
    } else if (gameModeStatusCode == GameModeStatusCode.CampaignModeCompleted) {
      alert.setContentText(
          "Goblin triumph! You completed the campaign! All the mirrors in the right place and the laser on point. Goblin party time! "
              + okAlertMessage);
      alert.setGraphic(imageAlertSmiling);
      alert.showAndWait();
      primaryStage
          .getScene()
          .setRoot(
              new LevelChoosePane(
                  primaryStage, new SceneLevelChooseController(controller.getGameEngine())));
    } else if (gameModeStatusCode == GameModeStatusCode.SandboxLevelCompleted) {
      alert.setTitle("Level Solved");
      alert.setHeaderText("Specific Sandbox Level Solved, you can be proud!");
      alert.setContentText(
          "Congratulations! You have solved the level. Click OK to return to the level menu.");
      alert.showAndWait();
      primaryStage
          .getScene()
          .setRoot(
              new LevelChoosePane(
                  primaryStage, new SceneLevelChooseController(controller.getGameEngine())));
    } else if (gameModeStatusCode == GameModeStatusCode.SandboxLevelFailed) {
    } else {
      alert.setTitle("Easter Egg");
      alert.setContentText(
          "Goblin whoop! You found a sneaky surprise! An easter egg hidden just for goblin eyes! What could it be? Shiny treasures or goblin tricks? Great find!");
      alert.setGraphic(imageAlertEasterEgg);
      alert.showAndWait();
    }
  }

  private void setAlertText(
      Alert alert, GameModeStatusCode gameModeStatusCode, ScenePlayGameController controller) {
    String headerText =
        "My goblin friend, i must tell you that your solution makes me say:\n\n"
            + controller.getGameEngine().getVerificationResult().statusCode.toString();
    String title = gameModeStatusCode.toString();

    alert.setHeaderText(headerText);
    alert.setTitle(title);
  }
}
