package com.ov.mediconnecthopsitalapplication;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/login.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root, 380, 420);
        stage.setTitle("MediConnect Application - Login Page");
//        stage.initStyle(StageStyle.UNDECORATED); // This is to remove the default window decorations

        var iconUrl = MainApplication.class.getResource("/images/hospital.png");
        if (iconUrl != null) {
            stage.getIcons().add(new Image(iconUrl.toExternalForm()));
        } else {
            System.err.println("[WARN] medicine.png not found");
        }

        var cssUrl = MainApplication.class.getResource("/loginCSS.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        } else {
            System.err.println("[WARN] LoginPage.css not found");
        }
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
