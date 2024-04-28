package View.Controllers;

import View.ColorChooser.ButtonColorChooser;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseButton;
import javafx.scene.media.AudioClip;
import javafx.scene.text.Font;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class LaserGameButtons extends Button {


    private final String FONT_PATH = "src/main/Resources/Fonts/Pixellettersfull.ttf";
    private final String BUTTON_PRESSED_STYLE = "-fx-background-color: transparent;" +
        "                        -fx-background-image: url('Buttons/red_button00.png');"
                                + "-fx-background-size: cover;";

    private final String BUTTON_FREE_STYLE = "-fx-background-color: transparent; -fx-background-image: url('Buttons/red_button01.png');"
                                                + "-fx-background-size: cover;";

    private final String BUTTON_FREE_STYLE_BACK = "-fx-background-color: transparent; -fx-background-image: url('Buttons/red_sliderLeft.png');"
                                                + "-fx-background-size: cover;";

    public LaserGameButtons(String text) {
        setText(text);
        setButtonFont();
        setPrefWidth(190);
        setPrefHeight(49);
        setStyle(BUTTON_FREE_STYLE);
        initializeButtonListeners();
    }
    public LaserGameButtons(String text, ButtonColorChooser color) {
        setText(text);
        setButtonFont();
        setPrefWidth(190);
        setPrefHeight(49);
        setStyle(BUTTON_FREE_STYLE);
        initializeButtonListeners();
    }

    public LaserGameButtons() {
        setPrefWidth(70);
        setPrefHeight(55);
        setStyle(BUTTON_FREE_STYLE_BACK);
        initializeButtonListeners();
    }

    private void setButtonFont () {
        try {
            setFont(Font.loadFont(new FileInputStream(FONT_PATH), 32));
        } catch (FileNotFoundException e) {
            setFont(Font.font("Verdana", 23));
        }

    }
    public void setButtonFont (int i) {
        try {
            setFont(Font.loadFont(new FileInputStream(FONT_PATH), i));
        } catch (FileNotFoundException e) {
            setFont(Font.font("Verdana", 23));
        }

    }


    private void setBUTTON_PRESSED_STYLE () {
        setStyle(BUTTON_PRESSED_STYLE);
        setPrefHeight(45);
        setLayoutY(getLayoutY() + 4);

    }

    private void setBUTTON_FREE_STYLE () {
        setStyle(BUTTON_FREE_STYLE);
        setPrefHeight(49);
        setLayoutY(getLayoutY() - 4);
    }

    private void initializeButtonListeners() {
        setOnMousePressed(e -> {
            playClickSound();
            if (e.getButton().equals(MouseButton.PRIMARY)) {
                setBUTTON_PRESSED_STYLE();
            }
        });

        setOnMouseReleased(e -> {
            if (e.getButton().equals(MouseButton.PRIMARY)) {
                setBUTTON_FREE_STYLE();
            }
        });

        setOnMouseEntered(e -> setEffect(new DropShadow()));
        setOnMouseExited(e -> setEffect(null));
    }

    private void playClickSound () {
        AudioClip audio = new AudioClip(
                new File("src/main/Resources/Sounds/button-click.mp3").toURI().toString());
        audio.setVolume(0.5);
        audio.play();
    }

}
