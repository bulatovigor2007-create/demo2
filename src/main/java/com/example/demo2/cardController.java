package com.example.demo2;

import Model.Product;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.File;

public class cardController {
    @FXML
    private Label txtManName;
    @FXML
    private Label txtCategory;
    @FXML
    private Label txtCount;
    @FXML
    private Label txtSostav;
    @FXML
    private Label txtPrice;
    @FXML
    private ImageView img;

    public void setCard(Product p){
        txtManName.setText(p.getManufacturer()+" | "+p.getProduct_name());
        txtCategory.setText("Категория: "+p.getCategory());
        txtCount.setText("Количество: "+String.valueOf(p.getQuantity()));
        txtPrice.setText(String.valueOf(p.getPrice()));
        txtSostav.setText(p.getDescription());


        File file = new File(p.getImg());
        Image image = new Image(file.toURI().toString());
        img.setImage(image);
    }
}
