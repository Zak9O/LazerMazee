package View;

import javafx.application.Application;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class LaserGameUI extends Application {
    @Override
    public void start(Stage primaryStage) {
        SceneStart start = new SceneStart(primaryStage);
        primaryStage.setScene(start.getStartScene());
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
