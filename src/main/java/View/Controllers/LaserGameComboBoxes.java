package View.Controllers;

import Main.Campaign.Campaign;
import javafx.scene.control.ComboBox;
import javafx.scene.input.MouseButton;

import javafx.scene.text.Font;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;


public class LaserGameComboBoxes<T> extends ComboBox {

    private final String FONT_PATH = "src/main/Resources/Fonts/Pixellettersfull.ttf";
    private final String COMBOBOX_PRESSED_STYLE = "-fx-background-color: transparent;" +
            "                        -fx-background-image: url('Buttons/red_button00.png');"
            + "-fx-background-size: cover;";

    private final String COMBOBOX_FREE_STYLE = "-fx-background-color: transparent; -fx-background-image: url('Buttons/red_button01.png');"
            + "-fx-background-size: cover;";


    public LaserGameComboBoxes(String text) {
        setPromptText(text);
        setPrefHeight(49);
        setPrefWidth(190);
        setStyle(COMBOBOX_FREE_STYLE + "-fx-font-size: 20px;");
        initializeComboBoxListeners();
    }

    private void setCOMBOBOX_PRESSED_STYLE() {
        setStyle(COMBOBOX_PRESSED_STYLE);
        setPrefHeight(45);
        setLayoutY(getLayoutY() + 4);
    }

    private void setCOMBOBOX_FREE_STYLE() {
        setStyle(COMBOBOX_FREE_STYLE);
        setPrefHeight(49);
        setLayoutY(getLayoutY() - 4);
    }



    private void initializeComboBoxListeners() {
        showingProperty().addListener((obs, wasShowing, isNowShowing) -> {
            if (isNowShowing) {
                setCOMBOBOX_PRESSED_STYLE();
            } else {
                setCOMBOBOX_FREE_STYLE();
            }
        });
    }

    public T getTypedValue() {
        return (T) super.getValue();
    }


}