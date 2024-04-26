package View.Controllers;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

public class DefineUsername extends HBox {

    private final String FONT_PATH = "src/main/Resources/Fonts/Pixellettersfull.ttf";


    public DefineUsername() {
        Label username = new Label("Username: ");
        TextField usernameField = new TextField();
        this.getChildren().addAll(username, usernameField);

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
