package View;

import View.Views.ScenePlayGame;
import View.Views.SceneStart;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.text.Font;
import javafx.stage.Stage;



public class LaserGameUI extends Application {
    @Override
    public void start(Stage primaryStage) {


        String style = this.getClass().getResource("/styling.css").toExternalForm();

        SceneStart sceneSTART = new SceneStart(primaryStage);
        Scene scene = sceneSTART.getStartScene();

        // closes the window if ESC is pressed
        primaryStage.addEventHandler(KeyEvent.KEY_RELEASED, (KeyEvent event) -> {
            if (KeyCode.ESCAPE == event.getCode()) {
                primaryStage.close();
            }
        });

        // insert styling later Mathias >:(
        //scene.getStylesheets().add(style);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.setTitle("Laser Maze");
        primaryStage.show();
    }


    public static void main(String[] args) {
        launch(args);
    }
}
