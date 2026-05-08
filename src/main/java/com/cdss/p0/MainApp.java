package com.cdss.p0;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

/**
 * Teammate 1: App Bootstrap & Navigation
 */
public class MainApp extends Application {
    private static Stage primaryStage;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        primaryStage.setTitle("CDSS: University Path Finder");
        
        // Custom transparent style for a modern look
        // primaryStage.initStyle(StageStyle.TRANSPARENT);
        
        showView("/com/cdss/view/Splash.fxml");
        primaryStage.show();
    }

    public static void showView(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(MainApp.class.getResource(fxmlPath));
            Parent root = loader.load();
            Scene scene = new Scene(root, 1100, 750);
            scene.setFill(Color.TRANSPARENT);
            scene.getStylesheets().add(MainApp.class.getResource("/com/cdss/style/main.css").toExternalForm());
            primaryStage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
