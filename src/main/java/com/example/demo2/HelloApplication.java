package com.example.demo2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Image image = new Image(getClass().getResourceAsStream("/chudo_obuv.png"));
        stage.getIcons().add(image);
        Scene scene = new Scene(fxmlLoader.load(), 1000, 800);
        stage.setTitle("Авторизация");
        stage.setScene(scene);
        stage.show();

    }
}
