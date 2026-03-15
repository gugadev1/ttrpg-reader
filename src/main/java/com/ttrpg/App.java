package com.ttrpg;

import atlantafx.base.theme.PrimerDark;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Set AtlantaFX Theme
        Application.setUserAgentStylesheet(new PrimerDark().getUserAgentStylesheet());

        Label titleLabel = new Label("TTRPG Reader");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        Button rollDiceBtn = new Button("Roll d20");
        rollDiceBtn.getStyleClass().addAll("accent"); // AtlantaFX specific class

        Label resultLabel = new Label("Result: --");

        rollDiceBtn.setOnAction(e -> {
            int result = (int) (Math.random() * 20) + 1;
            resultLabel.setText("Result: " + result);
        });

        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(titleLabel, rollDiceBtn, resultLabel);

        Scene scene = new Scene(root, 600, 400);

        primaryStage.setTitle("TTRPG Reader");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
