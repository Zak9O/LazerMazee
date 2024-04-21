package View.Controllers;

import javafx.animation.TranslateTransition;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.SceneAntialiasing;
import javafx.scene.SubScene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.image.Image;
import javafx.scene.text.Font;
import javafx.util.Duration;

public class LaserMazeSubScenes extends SubScene {

    private final static String FONT_PATH = "src/main/Resources/Fonts/Pixellettersfull.ttf";
    private final static String BACKGROUND_PATH = "/SubScene/red_panel.png";
    private final static int WIDTH = 600;
    private final static int HEIGHT = 400;

    private boolean isHidden;

    public LaserMazeSubScenes() {
        super(new AnchorPane(), WIDTH, HEIGHT);
        this.getRoot().setStyle("-fx-background-color: transparent;");
        prefWidth(WIDTH);
        prefHeight(HEIGHT);

        Image image = new Image(BACKGROUND_PATH, WIDTH, HEIGHT, false, true);
        ImageView backgroundImage = new ImageView(image);
        backgroundImage.setStyle("-fx-background-color: transparent");
        AnchorPane root2 = (AnchorPane) this.getRoot();
        root2.getChildren().add(backgroundImage);
        backgroundImage.toBack();

        setLayoutX(1024);
        setLayoutY(180);




    }

    public ObservableList<Node> getPaneChildren() {
        return ((Pane) this.getRoot()).getChildren();
    }

    public void moveSubScene() {
        TranslateTransition transition = new TranslateTransition();
        transition.setDuration(Duration.seconds(0.3));
        transition.setNode(this);

        if (isHidden){
            transition.setToX(-676);
            isHidden = false;
        } else {
            isHidden = true;
            transition.setToX(0);
        }

        transition.play();

    }


}
