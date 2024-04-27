package View.Controllers;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.image.Image;
import javafx.scene.layout.BackgroundImage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class InfoLabel extends Label {

    private final String FONT_PATH = "src/main/Resources/Fonts/Pixellettersfull.ttf";

    public final String BACKGROUND_PATH = "Buttons/Yellow/yellow_button06.png";
    public InfoLabel(String text) {
        setPrefWidth(380);
        setPrefHeight(49);
        setText(text);
        setWrapText(true);
        setLabelFont(23);
        setAlignment(Pos.CENTER);



    }

    public InfoLabel(String text, Color color) {
        setPrefWidth(380);
        setPrefHeight(49);
        setText(text);
        setWrapText(true);
        setLabelFont(23);
        setAlignment(Pos.CENTER);
        setTextFill(color);


    }


    public InfoLabel(String text, Color color, int width, int height) {
        setPrefWidth(width);
        setPrefHeight(height);
        setText(text);
        setWrapText(true);
        setLabelFont(23);
        setAlignment(Pos.CENTER);
        setTextFill(color);


    }

    public void setBackGroundForLabel() {
        BackgroundImage backgroundImage = new BackgroundImage(new Image(BACKGROUND_PATH, 380, 49, false, true), BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, null);
        setBackground(new Background(backgroundImage));
    }

    public void setBackGroundForLabel(int width, int height) {
        BackgroundImage backgroundImage = new BackgroundImage(new Image(BACKGROUND_PATH, width, height, false, true), BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, null);
        setBackground(new Background(backgroundImage));
    }


    public void setLabelFont(int size) {
        try {
            setFont(Font.loadFont(new FileInputStream(FONT_PATH), size));
        } catch (FileNotFoundException e) {

            setFont(Font.font("Verdana", size));
        }
    }





}
