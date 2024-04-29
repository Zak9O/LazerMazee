package View.Controllers;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class DefineUsername extends HBox {

    private final String FONT_PATH = "src/main/Resources/Fonts/Pixellettersfull.ttf";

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
        double opacity = 0.5; // Set your desired opacity here, between 0.0 (transparent) and 1.0 (opaque)
        Color colorWithOpacity = originalColor.deriveColor(0, 1, 1, opacity);
        this.setBackground(new Background(new BackgroundFill(colorWithOpacity, new CornerRadii(10), Insets.EMPTY)));




    }

    private void createBackground() {
        Color originalColor = Color.LIGHTGRAY;
        double opacity = 0.5; // Set your desired opacity here, between 0.0 (transparent) and 1.0 (opaque)
        Color colorWithOpacity = originalColor.deriveColor(0, 1, 1, opacity);
        this.setBackground(new Background(new BackgroundFill(colorWithOpacity, new CornerRadii(10), new Insets(10, 10, 10, 10))));
    }
    public HBox getPane() {
        return this;

    }

    public TextField getUsernameField() {
        return (TextField) this.getChildren().get(1);
    }

    public LaserGameButtons createStartGameButton() {
        LaserGameButtons startButton = new LaserGameButtons("Start Game");
        startButton.setOnAction(e -> {



        });
        return startButton;
    }


}
