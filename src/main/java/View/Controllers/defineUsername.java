package View.Controllers;

import View.Views.SceneLevelChoose;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class defineUsername extends HBox {

    private final String FONT_PATH = "src/main/Resources/Fonts/Pixellettersfull.ttf";


    public defineUsername() {
        Label username = new Label("Username: ");
        TextField usernameField = new TextField();
        this.getChildren().addAll(username, usernameField);


    }

    public HBox getPane() {
        return this;

    }
    public LaserGameButtons createStartGameButton() {
        LaserGameButtons startButton = new LaserGameButtons("Start Game");
        startButton.setOnAction(e -> {



        });
        return startButton;
    }


}
