package com.ttrpg;

import atlantafx.base.theme.PrimerDark;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        Application.setUserAgentStylesheet(new PrimerDark().getUserAgentStylesheet());

        BorderPane root = new BorderPane();
        root.setTop(createTopBar());
        root.setLeft(createLeftSidebar());
        root.setCenter(createCenterContent());
        // Removing bottom and right bars per request

        Scene scene = new Scene(root, 1200, 800);
        primaryStage.setTitle("TTRPG Reader - Wireframe");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private HBox createTopBar() {
        HBox top = new HBox(10);
        top.setPadding(new Insets(5, 15, 5, 15));
        top.setAlignment(Pos.CENTER_LEFT);
        top.setStyle("-fx-background-color: #2d333b; -fx-border-color: #1e2329; -fx-border-width: 0 0 1 0;");

        Button menuBtn = new Button("≡");
        menuBtn.getStyleClass().addAll("button", "flat");

        Region spacer1 = new Region();
        HBox.setHgrow(spacer1, Priority.ALWAYS);
        
        Label titlePlaceholder = new Label("--- Application Title ---");
        titlePlaceholder.setStyle("-fx-font-weight: bold; -fx-text-fill: #adbac7;");
        
        Region spacer2 = new Region();
        HBox.setHgrow(spacer2, Priority.ALWAYS);
        
        HBox windowControls = new HBox(8);
        windowControls.setAlignment(Pos.CENTER);
        windowControls.getChildren().addAll(
                new Circle(6, Color.web("#535c66")),
                new Circle(6, Color.web("#535c66")),
                new Circle(6, Color.web("#535c66"))
        );

        top.getChildren().addAll(menuBtn, spacer1, titlePlaceholder, spacer2, windowControls);
        return top;
    }

    private VBox createLeftSidebar() {
        VBox left = new VBox(15);
        left.setPadding(new Insets(15));
        left.setStyle("-fx-background-color: #22272e; -fx-border-color: #1e2329; -fx-border-width: 0 1 0 0;");

        // The Search Bar moved to left sidebar
        Label searchLabel = new Label("SEARCH");
        searchLabel.setStyle("-fx-text-fill: #adbac7; -fx-font-family: serif; -fx-font-size: 14px;");
        TextField searchField = new TextField();
        searchField.setPromptText("Search...");
        
        VBox searchBox = new VBox(5);
        searchBox.getChildren().addAll(searchLabel, searchField);
        left.getChildren().add(searchBox);

        HBox statsArea = new HBox(15);
        
        // Icon column
        VBox iconCol = new VBox(10);
        iconCol.setAlignment(Pos.TOP_CENTER);
        for (int i = 0; i < 8; i++) {
            Rectangle rect = new Rectangle(30, 30, Color.web("#444c56"));
            rect.setArcWidth(8);
            rect.setArcHeight(8);
            iconCol.getChildren().add(rect);
        }

        Region iconSpacer = new Region();
        VBox.setVgrow(iconSpacer, Priority.ALWAYS);
        iconCol.getChildren().add(iconSpacer);
        
        Rectangle bottomIcon = new Rectangle(30, 30, Color.web("#444c56"));
        bottomIcon.setArcWidth(8); bottomIcon.setArcHeight(8);
        iconCol.getChildren().add(bottomIcon);

        // Stats column
        VBox statsCol = new VBox(10);
        for (int i = 0; i < 10; i++) {
            statsCol.getChildren().add(new Rectangle(150, 20, Color.web("#444c56")));
        }
        
        HBox circles = new HBox(8);
        for (int i=0; i<5; i++) circles.getChildren().add(new Circle(11, Color.web("#444c56")));
        statsCol.getChildren().add(circles);

        Region statsSpacer = new Region();
        VBox.setVgrow(statsSpacer, Priority.ALWAYS);
        statsCol.getChildren().add(statsSpacer);

        Rectangle portrait = new Rectangle(150, 150, Color.web("#444c56"));
        statsCol.getChildren().add(portrait);

        HBox diceBox = new HBox(10);
        diceBox.setAlignment(Pos.CENTER);
        for (int i=0; i<4; i++) diceBox.getChildren().add(new Rectangle(25, 25, Color.web("#444c56")));
        statsCol.getChildren().add(diceBox);

        statsArea.getChildren().addAll(iconCol, statsCol);
        left.getChildren().add(statsArea);
        
        return left;
    }

    private Node createCenterContent() {
        VBox page = new VBox(20);
        page.setPadding(new Insets(40));
        page.setStyle("-fx-background-color: #f0f6fc; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 10, 0, 0, 5);"); 
        page.setMaxWidth(800);

        // Placeholder for main title
        Rectangle titlePlaceholder = new Rectangle(400, 35, Color.web("#d0d7de"));
        HBox titleBox = new HBox(titlePlaceholder);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(0, 0, 20, 0));

        HBox columns = new HBox(40);
        
        // Left Column Placeholder layout
        VBox leftCol = new VBox(20);
        leftCol.setPrefWidth(350);
        Rectangle imgPlace1 = new Rectangle(350, 200, Color.web("#d0d7de"));
        Rectangle imgPlace2 = new Rectangle(350, 200, Color.web("#d0d7de"));
        
        VBox textLinesLeft = new VBox(8);
        textLinesLeft.getChildren().addAll(
            new Rectangle(350, 12, Color.web("#d0d7de")),
            new Rectangle(350, 12, Color.web("#d0d7de")),
            new Rectangle(350, 12, Color.web("#d0d7de")),
            new Rectangle(280, 12, Color.web("#d0d7de"))
        );
        leftCol.getChildren().addAll(imgPlace1, imgPlace2, textLinesLeft);

        // Right Column Placeholder layout
        VBox rightCol = new VBox(15);
        rightCol.setPrefWidth(350);
        
        // Title placeholder section
        VBox section1 = new VBox(8);
        section1.getChildren().addAll(
            new Rectangle(200, 24, Color.web("#d0d7de")),
            new Rectangle(350, 12, Color.web("#d0d7de")),
            new Rectangle(350, 12, Color.web("#d0d7de")),
            new Rectangle(250, 12, Color.web("#d0d7de"))
        );

        // Stats blocks placeholders
        VBox section2 = new VBox(8);
        section2.getChildren().addAll(
            new Rectangle(120, 18, Color.web("#d0d7de")), // subtitle
            new Rectangle(350, 80, Color.web("#d0d7de"))  // table placeholder
        );

        // Proficiencies blocks placeholders
        VBox section3 = new VBox(8);
        section3.getChildren().addAll(
            new Rectangle(150, 18, Color.web("#d0d7de")), // subtitle
            new Rectangle(350, 12, Color.web("#d0d7de")),
            new Rectangle(300, 12, Color.web("#d0d7de"))
        );

        // Abilities blocks placeholders
        VBox section4 = new VBox(8);
        section4.getChildren().addAll(
            new Rectangle(100, 18, Color.web("#d0d7de")), // subtitle
            new Rectangle(180, 12, Color.web("#d0d7de")),
            new Rectangle(180, 12, Color.web("#d0d7de")),
            new Rectangle(180, 12, Color.web("#d0d7de"))
        );
        
        rightCol.getChildren().addAll(section1, section2, section3, section4);

        columns.getChildren().addAll(leftCol, rightCol);
        page.getChildren().addAll(titleBox, columns);

        ScrollPane scroll = new ScrollPane(page);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: #1e2329;"); 
        
        StackPane canvas = new StackPane(scroll);
        canvas.setStyle("-fx-background-color: #1e2329;");
        canvas.setPadding(new Insets(20, 50, 20, 50));
        
        StackPane.setAlignment(page, Pos.TOP_CENTER);
        canvas.getChildren().add(page);
        scroll.setContent(canvas);

        return scroll;
    }
}
