package View;

import View.Views.SceneStartPane;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class LaserGameUI extends Application {
    @Override
    public void start(Stage primaryStage) {

        Scene scene = new Scene(new AnchorPane(), 800, 800);
        AnchorPane root = (new SceneStartPane(primaryStage)).getAnchorPaneRoot();
        scene.setRoot(root);
        String style = this.getClass().getResource("/styling.css").toExternalForm();
        scene.getStylesheets().add(style);

        primaryStage.setScene(scene);
        primaryStage.setTitle("Laser Maze");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
