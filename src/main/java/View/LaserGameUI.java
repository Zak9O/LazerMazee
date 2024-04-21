package View;

import View.Views.SceneStartPane;
import javafx.animation.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.media.AudioClip;
import javafx.scene.media.MediaPlayer;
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
        AnchorPane root = (new SceneStartPane(primaryStage)).getAnchorPaneRoot();
        scene.setRoot(root);
        String style = this.getClass().getResource("/styling.css").toExternalForm();
        backGroundPaneAnimation(root);

        scene.getStylesheets().add(style);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Laser Maze");
        // PlaySummoningSound();
        primaryStage.show();
    }

    public void backGroundPaneAnimation(AnchorPane root) {

        Image image = new Image("backgrounds/goblinLaserMaze.png");

        ImageView imageView = new ImageView(image);
        ImageView imageView2 = new ImageView(image);

        imageView2.setTranslateY(image.getHeight());

        root.getChildren().addAll(imageView,imageView2);

        imageView.toBack();
        imageView2.toBack();

        // Create and configure the fade-in transition for imageView
        FadeTransition fadeIn1 = new FadeTransition(Duration.seconds(1), imageView);
        fadeIn1.setFromValue(0.0);
        fadeIn1.setToValue(1.0);
        fadeIn1.play();

        // Create and configure the fade-in transition for imageView2
        FadeTransition fadeIn2 = new FadeTransition(Duration.seconds(1), imageView2);
        fadeIn2.setFromValue(0.0);
        fadeIn2.setToValue(1.0);
        fadeIn2.play();

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO,
                        new KeyValue(imageView.translateYProperty(), 0, Interpolator.LINEAR),
                        new KeyValue(imageView2.translateYProperty(), image.getHeight(), Interpolator.LINEAR)
                ),
                new KeyFrame(Duration.seconds(15),
                        new KeyValue(imageView.translateYProperty(), -image.getHeight(), Interpolator.LINEAR),
                        new KeyValue(imageView2.translateYProperty(), 0, Interpolator.LINEAR)
                )
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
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
