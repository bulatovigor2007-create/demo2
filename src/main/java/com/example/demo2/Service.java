package com.example.demo2;

import Model.Korzina;
import Model.Order;
import Model.Product;
import Model.User;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class Service {
    public static User user;
    public static Product product;
    public static ArrayList<Korzina> zakazlist = new ArrayList<>();
    public static Order order;
    public void loadScene(String fxml,String title) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(fxml));
        Scene scene = new Scene(fxmlLoader.load(), 1000, 800);
        Stage stage = new Stage();
        stage.setTitle(title);
        stage.setScene(scene);
        stage.show();
    }
    public void showAlert(String title,String text,int type){
        Alert alert;
        if(type == 0){
            alert = new Alert(Alert.AlertType.CONFIRMATION);
        }
        else if (type == 1){
            alert = new Alert(Alert.AlertType.ERROR);
        }
        else{
            alert = new Alert(Alert.AlertType.INFORMATION);
        }
        alert.setTitle(title);
        alert.setContentText(text);
        alert.showAndWait();

    }
}
