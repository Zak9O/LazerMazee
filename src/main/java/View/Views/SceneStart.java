package View.Views;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.net.URL;

public class SceneStart {

    private Stage primaryStage;
    private Scene startScene;

    public SceneStart(Stage primarystage) {
        this.primaryStage = primarystage;
        startScene = createStartScene();
        applyStyling();
    }






    public Scene createStartScene() {
        AnchorPane anchorPane = new AnchorPane();
        Label headerLabel = createHeaderLabel(); // Create the header label
        AnchorPane.setTopAnchor(headerLabel, 20.0);
        AnchorPane.setLeftAnchor(headerLabel, 0.0);
        AnchorPane.setRightAnchor(headerLabel, 0.0);

        Button startButton = createStartButton();
        Button helpButton = createHelpButton();

        startButton.setPrefSize(200,50);
        helpButton.setPrefSize(200,50);

        VBox vb = new VBox(2);
        vb.getChildren().addAll(startButton, helpButton);

        vb.setAlignment(Pos.CENTER); // Align the VBox to the center

        // Add the VBox to the AnchorPane
        anchorPane.getChildren().addAll(headerLabel, vb);

        // Bind the VBox layout properties to the center of the AnchorPane
        AnchorPane.setLeftAnchor(vb,0.0);
        AnchorPane.setTopAnchor(vb,0.0);
        AnchorPane.setBottomAnchor(vb,0.0);
        AnchorPane.setRightAnchor(vb,0.0);
        Scene scene = new Scene(anchorPane, 800, 600); // Set preferred width and height of the scene

        return scene;
    }

    private Button createHelpButton() {

        Button helpButton = new Button("Help");
        helpButton.getStyleClass().add("button");

        return helpButton;

    }

    private Button createStartButton() {
        Button startButton = new Button("Start Game");
        startButton.getStyleClass().add("button");

        startButton.setOnMouseClicked(event -> {

            SceneLevelChoose sceneLevel = new SceneLevelChoose(primaryStage);
            primaryStage.setScene(sceneLevel.getLevelScene());
        });

        return startButton;

    }

    private Label createHeaderLabel() {
        Label headerLabel = new Label("LASER GAME");
        headerLabel.getStyleClass().add("label-heading");
        return headerLabel;
    }



    public Scene getStartScene() {
        return startScene;
    }

    public void setStartScene(Scene startScene) {
        this.startScene = startScene;
    }

    public void applyStyling() {
        startScene.getStylesheets().add(getClass().getResource("/styling.css").toString());
    }
}
