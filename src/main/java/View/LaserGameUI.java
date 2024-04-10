package View;

import javafx.application.Application;
import javafx.stage.Stage;

public class LaserGameUI extends Application {


    @Override
    public void start(Stage stage) throws Exception {
        stage.setTitle("Laser Game");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
