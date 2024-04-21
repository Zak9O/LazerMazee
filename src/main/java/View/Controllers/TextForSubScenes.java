package View.Controllers;

import javafx.geometry.Insets;
import javafx.scene.SubScene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class TextForSubScenes extends Label {

    private Label label;
    public TextForSubScenes(String text) {
        label = new Label();
        label.setPrefWidth(600);
        label.setPrefHeight(400);
        label.setText(text);
        label.setPadding(new Insets(40, 40, 40, 40));
        label.setWrapText(true);
        setFontLabel();
    }

    public Label getLabel() {
        return label;
    }

    private void setFontLabel() {
        setFont(Font.loadFont(getClass().getResourceAsStream("/Fonts/Pixellettersfull.ttf"), 23));
    }


}
