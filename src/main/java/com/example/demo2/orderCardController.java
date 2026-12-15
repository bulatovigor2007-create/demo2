package com.example.demo2;

import Model.Order;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class orderCardController {
    @FXML
    private Label txtFIO;
    @FXML
    private Label txtDate;
    @FXML
    private Label txtNumber;

    public void setCardOrder(Order o){
        txtNumber.setText("Номер № "+o.getNumber());
        txtFIO.setText(o.getFIO());
        txtDate.setText("Дата: "+o.getDate());
    }

}
