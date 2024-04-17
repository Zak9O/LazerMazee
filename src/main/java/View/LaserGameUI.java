package View;

import View.Views.SceneStart;
import javafx.application.Application;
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
