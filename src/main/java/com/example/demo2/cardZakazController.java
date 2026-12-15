package com.example.demo2;

import Model.Korzina;
import Model.Product;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.File;
import java.util.ArrayList;


public class cardZakazController {
    @FXML
    private ImageView img;
    @FXML
    private Label txtCount;
    @FXML
    private Label txtSize;
    @FXML
    private Label txtName;
    @FXML
    private Label txtItog;
    @FXML
    private Label txtMan;
    @FXML
    private Label txtPrice;
    public void setCard(Korzina k){
        File file = new File(k.getImg());
        Image image = new Image(file.toURI().toString());
        img.setImage(image);
        txtCount.setText("Количество: "+String.valueOf(k.getCount()));
        txtSize.setText("Размер: "+k.getSize());
        txtName.setText(k.getName());
        txtMan.setText("Производство: "+k.getManufactur());
        txtPrice.setText("За штуку: "+String.valueOf(k.getPrice()));
        txtItog.setText(String.valueOf("Итого: "+k.getItog()));
    }
}
