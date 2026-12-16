package com.example.demo2;

import Model.Korzina;
import Model.Product;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;

import java.io.IOException;
import java.sql.ResultSet;
import java.util.ArrayList;

public class korzinaController {
    @FXML
    private Button btnExit;
    @FXML
    private ListView<Node> listview;
    @FXML
    private Button btnZak;
    DBHandler dbHandler = new DBHandler();
    Service service = new Service();

    public void initialize() throws IOException {
        for (Korzina p : Service.zakazlist) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ZakazCard.fxml"));
            Node root = fxmlLoader.load();
            cardZakazController controller1 = fxmlLoader.getController();
            controller1.setCard(p);
            listview.getItems().add(root);
        }
    }

    public void onExit(ActionEvent actionEvent) throws IOException {
        btnExit.getScene().getWindow().hide();
        service.loadScene("menu.fxml", "Меню");
    }

    public void onZak(ActionEvent actionEvent) throws Exception {
        dbHandler.DBConnection();
        String getMaxQuery = "SELECT MAX(number_order) FROM \"order\"";
        ResultSet rs = dbHandler.insertQuery(getMaxQuery);
        int nextNumber = 1;
        if (rs.next()) {
            nextNumber = rs.getInt(1)+1;
        }
        rs.close();


        for (Korzina zk : Service.zakazlist) {



            dbHandler.DBConnection();
            String query = String.format("insert into \"order\" (user_id,date,number_order) values\n" +
                    "(%d,CURRENT_DATE,%d)\n", Service.user.getId(), nextNumber);
            dbHandler.executeUpdate(query);
            String getMaxId = "SELECT MAX(order_id) FROM \"order\"";
            ResultSet rs1 = dbHandler.insertQuery(getMaxId);
            int nextId = 1;
            if (rs1.next()) {
                nextId = rs1.getInt(1);
            }
            rs1.close();
            String si = String.format("select si.id\n" +
                    "from stock_items si \n" +
                    "inner join \"size\" s on si.size=s.id \n" +
                    "where product_id = %d and s.size = %d", zk.getId(),Integer.parseInt(zk.getSize()));
            ResultSet siq = dbHandler.insertQuery(si);
            int ziId = 1;
            if(siq.next()){
                ziId = siq.getInt(1);
            }
            siq.close();
            String query1 = String.format("insert into order_items values \n" +
                    "(%d,%d,%d,%d)", nextId,ziId,zk.getCount(),zk.getItog());
            dbHandler.executeUpdate(query1);
            String query3 =String.format("update stock_items si\n" +
                    " set quantity = quantity - %d\n" +
                    " from \"size\" s \n" +
                    " where si.product_id = %d and s.id = si.\"size\" and s.\"size\" = %s",zk.getCount(),
                    zk.getId(),zk.getSize());
            dbHandler.executeUpdate(query3);
        }
        Service.zakazlist.clear();
        service.showAlert("Уведомление", "Заказ отправлен", 2);
        btnZak.getScene().getWindow().hide();
        service.loadScene("menu.fxml", "Меню");
    }
}
