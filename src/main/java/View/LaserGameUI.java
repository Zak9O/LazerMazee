package View;

import View.Controllers.GameSounds;
import View.Controllers.SceneStartController;
import View.Views.SceneStartPane;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

import javafx.scene.media.Media;

import java.nio.file.Paths;
import java.io.File;
public class LaserGameUI extends Application {
    private MediaPlayer mediaPlayer;

    @Override
    public void start(Stage primaryStage) {



        Scene scene;
        int HEIGHT = 800;
        int WIDTH = 1000;
        AnchorPane root = (new SceneStartPane(primaryStage, new SceneStartController())).getAnchorPaneRoot();
        scene = new Scene(root,
                WIDTH,
                HEIGHT);
        scene.setRoot(root);

        primaryStage.setResizable(false);

        primaryStage.addEventHandler(KeyEvent.KEY_RELEASED, (KeyEvent event) -> {
            if (KeyCode.ESCAPE == event.getCode()) {
                primaryStage.close();
            }
        });

        primaryStage.setScene(scene);
        primaryStage.setTitle("Laser Maze");
        playSounds();
        primaryStage.show();
    }

    private static void playSounds() {
        GameSounds.playSummoningSound();
        GameSounds.playBackgroundMusic();
    }


    public static void main(String[] args) {
        launch(args);
    }
}
