package Controllers;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class DefineUsername extends HBox {

  public DefineUsername() {
    InfoLabel username = new InfoLabel("Username: ");
    username.setLabelFont(28);
    username.setPrefWidth(150);
    TextField usernameField = new TextField();
    usernameField.setPromptText("Enter your username");
    usernameField.setPrefWidth(150);
    this.getChildren().addAll(username, usernameField);

    setMargin(usernameField, new Insets(0, 15, 0, 0));

    setPropertiesForHBox();
  }

  private void setPropertiesForHBox() {

    this.setPadding(new Insets(10, 10, 10, 10));
    this.setAlignment(Pos.CENTER);
    Color originalColor = Color.LIGHTGRAY;
    double opacity =
        0.5; // Set your desired opacity here, between 0.0 (transparent) and 1.0 (opaque)
    Color colorWithOpacity = originalColor.deriveColor(0, 1, 1, opacity);
    this.setBackground(
        new Background(new BackgroundFill(colorWithOpacity, new CornerRadii(10), Insets.EMPTY)));
  }

  public TextField getUsernameField() {
    return (TextField) this.getChildren().get(1);
  }

}
