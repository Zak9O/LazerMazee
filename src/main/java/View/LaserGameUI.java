package View;

import View.Controllers.SceneStartController;
import View.Views.SceneStartPane;
import javafx.animation.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.scene.media.AudioClip;
import javafx.scene.media.MediaPlayer;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import javafx.util.Duration;

import javafx.scene.media.Media;

import javafx.scene.media.MediaPlayer;
import java.io.File;

public class LaserGameUI extends Application {

    @Override
    public void start(Stage primaryStage) {



        Scene scene;
        int HEIGHT = 800;
        int WIDTH = 1000;
        scene = new Scene(new AnchorPane(),
                WIDTH,
                HEIGHT);
        AnchorPane root = (new SceneStartPane(primaryStage, new SceneStartController())).getAnchorPaneRoot();
        scene.setRoot(root);
        String style = this.getClass().getResource("/styling.css").toExternalForm();

        scene.getStylesheets().add(style);

        primaryStage.setResizable(false);

        // PRESS ESC TO CLOSE WINDOW
        primaryStage.addEventHandler(KeyEvent.KEY_RELEASED, (KeyEvent event) -> {
            if (KeyCode.ESCAPE == event.getCode()) {
                primaryStage.close();
            }
        });

        primaryStage.setScene(scene);
        primaryStage.setTitle("Laser Maze");
        // PlaySummoningSound();
        primaryStage.show();
    }



    public void PlaySummoningSound () {
        AudioClip audio = new AudioClip(
                        new File("src/main/Resources/Sounds/StartSound.mp3").toURI().toString());
        audio.play();

    }


    public static void main(String[] args) {
        launch(args);
    }
}
