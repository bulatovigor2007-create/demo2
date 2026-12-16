package com.example.demo2;

import Model.Korzina;
import Model.Order;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class spisokOrderController {
    @FXML
    private ListView<Node> listview;
    @FXML
    private Button btnExit;
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnRemove;
    @FXML
    private DatePicker txtDate;
    DBHandler dbHandler = new DBHandler();
    Service service = new Service();
    ArrayList<Korzina> arrayList = new ArrayList<>();

    public void initialize() throws Exception {
        if(Service.user.getRole().equals("Менеджер")){
            txtDate.setVisible(false);
            btnRemove.setVisible(false);
        }


        loadSpisok();
        loadListView();
    }

    private void loadListView() throws IOException {
        listview.getItems().clear();
        for(Korzina k: arrayList){
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ZakazCard.fxml"));
            Node root = fxmlLoader.load();
            cardZakazController controller = fxmlLoader.getController();
            controller.setCard(k);
            listview.getItems().add(root);
        }
    }

    private void loadSpisok() throws Exception {
        int number = Service.order.getNumber();
        dbHandler.DBConnection();
        String query =String.format(" select p.img,oi.id, p.product_name,m.manufacturer,p.price,s.\"size\",oi.quantity,oi.itog\n" +
                " from \"order\" o\n" +
                " inner join order_items oi on oi.order_id = o.order_id \n" +
                " inner join stock_items si on si.id = oi.stock_items_id \n" +
                " inner join \"size\" s on s.id = si.\"size\" \n" +
                " inner join product p on p.id = si.product_id \n" +
                " inner join manufacturer m on m.id = p.manufacturer \n" +
                " where o.number_order = %d",number);
        ResultSet rs = dbHandler.insertQuery(query);
        arrayList.clear();
        while(rs.next()){
            arrayList.add(new Korzina(rs.getInt("id") ,rs.getString("size"),
                    rs.getInt("quantity"),rs.getString("img"),rs.getString("product_name"),
                    rs.getInt("itog"),
                    rs.getString("manufacturer"),
                    rs.getInt("price")));
        }
        rs.close();


    }

    public void onExit(ActionEvent actionEvent) throws IOException {
        service.loadScene("Order.fxml","Список заказов");
        btnExit.getScene().getWindow().hide();
    }

    public void onAdd(ActionEvent actionEvent) throws IOException {
        service.loadScene("menu.fxml","Меню");
        btnAdd.getScene().getWindow().hide();
    }

    public void onRemove(ActionEvent actionEvent) throws Exception {
        int index = listview.getSelectionModel().getSelectedIndex();
        Korzina model = arrayList.get(index);
        int id = model.getId();
        dbHandler.DBConnection();
        String query = String.format(" delete from order_items oi\n" +
                " where oi.id = %d",id);
        dbHandler.executeUpdate(query);


        loadSpisok();
        loadListView();

    }

    public void onDate(ActionEvent actionEvent) throws Exception {
        String date = String.valueOf(txtDate.getValue());
        dbHandler.DBConnection();
        String query =String.format(" update \"order\" o \n" +
                " set date = '%s'\n" +
                " where o.number_order = %d",date,Service.order.getNumber());
        dbHandler.executeUpdate(query);
        service.showAlert("Уведомление", "Дата заказа изменена",2);
    }
}
