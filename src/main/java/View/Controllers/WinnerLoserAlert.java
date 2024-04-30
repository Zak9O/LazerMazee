package View.Controllers;

import javafx.scene.control.Alert;
import javafx.scene.image.ImageView;

public class WinnerLoserAlert extends Alert {


    public WinnerLoserAlert(AlertType alertType) {
        super(alertType);
    }

    private void createAlert(Alert.AlertType alertType, String contentText, ImageView graphic) {
        Alert alert = new Alert(alertType);
        alert.setContentText(contentText);
        alert.setGraphic(graphic);
        alert.showAndWait();
    }

    private void scaleAlertImages(ImageView imageView, double width, double height) {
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
        String okAndCancelAlertMessage = "Press OK to return to the main menu. Press Cancel to try again.";
        String contentText = "Oh no you lost to: " + winnerName + " " + okAndCancelAlertMessage;
        createAlert(Alert.AlertType.INFORMATION, contentText, imageAlertSad);
    }

    public void winnerAlert(String winnerName) {
        System.out.println("winner player is " + winnerName);
        ImageView imageAlertSmiling = createAndScaleImage("AlertImages/goblin_smiling.jpeg", 200, 200);
        String okAlertMessage = "Press OK to return to the main menu";
        String contentText = "Congratulations " + winnerName + " you won against all your rivals!!! " + okAlertMessage;
        createAlert(Alert.AlertType.INFORMATION, contentText, imageAlertSmiling);
    }


}
