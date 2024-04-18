package View;

import View.Views.SceneStart;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class LaserGameUI extends Application {
    @Override
    public void start(Stage primaryStage) {

        String style = this.getClass().getResource("/styling.css").toExternalForm();

        SceneStart sceneSTART = new SceneStart(primaryStage);
        Scene scene = sceneSTART.getStartScene();
        scene.getStylesheets().add(style);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Laser Maze");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
