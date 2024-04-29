package View.Controllers;

import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class TextForSubScene extends Text {

    private final String FONT_PATH = "src/main/Resources/Fonts/Pixellettersfull.ttf";

    public TextForSubScene(String text) {
        setText(text);
        setTextFont(23);
        setWrappingWidth(380);
        setTextAlignment(TextAlignment.JUSTIFY);

    }

    public void setTextFont(int size) {
        try {
            setFont(Font.loadFont(new FileInputStream(FONT_PATH), size));
        } catch (FileNotFoundException e) {

            setFont(Font.font("Verdana", size));
        }
    }

}
