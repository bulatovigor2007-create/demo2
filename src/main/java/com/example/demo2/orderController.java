package com.example.demo2;

import Model.Order;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.sql.ResultSet;
import java.util.ArrayList;

public class orderController {
    @FXML
    private Button btnExit;
    @FXML
    private ListView<Node> listView;
    ArrayList<Order> orderList = new ArrayList<>();
    DBHandler dbHandler = new DBHandler();
    Service service = new Service();
    public void initialize() throws Exception {
        loadCard();
        loadOrder();
    }

    private void loadOrder() throws IOException {
        for(Order o: orderList){
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("OrderCard.fxml"));
            Node root = fxmlLoader.load();
            orderCardController controller = fxmlLoader.getController();
            controller.setCardOrder(o);
            listView.getItems().add(root);

        }
    }

    private void loadCard() throws Exception {
        dbHandler.DBConnection();
        String query = "select u.id ,o.number_order, o.date,u.first_name ,u.midle_name,u.last_name\n" +
                "                                from \"order\" o \n" +
                "                                inner join \"user\" u on o.user_id = u.id\n" +
                "                                group by u.id,o.date,u.first_name ,u.midle_name,u.last_name,o.number_order \n" +
                "                                order by o.\"date\" desc";
        ResultSet rs = dbHandler.insertQuery(query);
        while(rs.next()){
            orderList.add(new Order(rs.getInt("number_order"),(rs.getString("first_name")+" "+rs.getString("midle_name")+
                    " "+rs.getString("last_name")),
                    rs.getString("date"),rs.getInt("id")));
        }
        rs.close();
    }

    public void onExit(ActionEvent actionEvent) throws IOException {
        btnExit.getScene().getWindow().hide();
        service.loadScene("menu.fxml","Меню");
    }

    public void onClick(MouseEvent mouseEvent) throws IOException {
        if(mouseEvent.getClickCount()>1) {
            int index = listView.getSelectionModel().getSelectedIndex();
            if (index>=0) {
                Service.order = orderList.get(index);
                listView.getScene().getWindow().hide();
                service.loadScene("SpisokOrder.fxml","Список позиций");
            }
        }
    }
}
