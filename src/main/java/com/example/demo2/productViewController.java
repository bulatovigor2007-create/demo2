package com.example.demo2;

import Model.Korzina;
import Model.Product;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.File;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class productViewController {
    @FXML
    private ComboBox<String> comboSize;
    @FXML
    private TextField txtField;

    @FXML
    private Label cattxt;

    @FXML
    private Label comtxt;

    @FXML
    private Label destxt;

    @FXML
    private ImageView img;

    @FXML
    private Label mantxt;

    @FXML
    private Label nametxt;

    @FXML
    private Label podcadtxt;

    @FXML
    private Label pricetxt;

    @FXML
    private Label quntxt;
    @FXML
    private Button btnAdd;
    @FXML
    private Button exit;
    @FXML
    private Button btnPozition;
    DBHandler dbHandler = new DBHandler();
    Service service = new Service();
    Product product = Service.product;
    public void initialize() throws Exception {
        loadSize();
        loadProductCard();
        if(Service.user.getRole().equals("Авторизованный пользователь")){
            btnPozition.setVisible(false);
        }
        else{
            btnAdd.setVisible(false);
        }

    }



    private void loadSize() throws Exception {
        dbHandler.DBConnection();
        String query =String.format("select s.size \n" +
                "from stock_items si \n" +
                "inner join size s on s.id = si.size \n" +
                "where si.product_id = %d",product.getId());
        ResultSet rs = dbHandler.insertQuery(query);
        while(rs.next()){
            comboSize.getItems().add(String.valueOf(rs.getInt("size")));
        }
        rs.close();

    }

    private void loadProductCard() {
        cattxt.setText(product.getCategory()); ;
        comtxt.setText(product.getComposition());
        destxt.setText(product.getDescription());
        File file = new File(product.getImg());
        Image image =new Image(file.toURI().toString());
        img.setImage(image);
        mantxt.setText(product.getManufacturer());
        nametxt.setText(product.getProduct_name());
        podcadtxt.setText(product.getPodcategory());
        pricetxt.setText(String.valueOf(product.getPrice()));
        quntxt.setText(String.valueOf(product.getQuantity()));
    }

    public void onExit(ActionEvent actionEvent) throws IOException, IOException {
        exit.getScene().getWindow().hide();
        service.loadScene("menu.fxml","Меню товаров");
        Service.product = null;
    }


    public void onAdd(ActionEvent actionEvent) throws Exception {
        int text = Integer.parseInt(txtField.getText());
        String query =String.format("select si.quantity \n" +
                        "from stock_items si \n" +
                        " inner join \"size\" s on s.id =si.\"size\"  "+
                        "where s.\"size\" = %d and si.product_id = %d",Integer.parseInt(comboSize.getValue()),
                product.getId());
        ResultSet rs = dbHandler.insertQuery(query);
        if(rs.next()){
            int value = rs.getInt("quantity");
            if(text>value){
                service.showAlert("Ошибка","Количество для заказа превышено\n" +
                        "Доступно по этому размеру: "+value,1);
            }
            else{
                Service.zakazlist.add(new Korzina(product.getId(),comboSize.getValue(),
                        text,product.getImg(),product.getProduct_name(),text* product.getPrice(), product.getManufacturer(),
                        product.getPrice()));
                service.showAlert("Уведомление","Позиция добавлена",2);
                btnAdd.getScene().getWindow().hide();
                service.loadScene("menu.fxml","Меню");
            }
        }
        rs.close();
    }

    public void onAddPozition(ActionEvent actionEvent) throws SQLException, IOException {
        int text = Integer.parseInt(txtField.getText());
        String query =String.format("select si.quantity \n" +
                        "from stock_items si \n" +
                        " inner join \"size\" s on s.id =si.\"size\"  "+
                        "where s.\"size\" = %d and si.product_id = %d",Integer.parseInt(comboSize.getValue()),
                product.getId());
        ResultSet rs = dbHandler.insertQuery(query);
        if(rs.next()){
            int value = rs.getInt("quantity");
            if(text>value){
                service.showAlert("Ошибка","Количество для заказа превышено\n" +
                        "Доступно по этому размеру: "+value,1);
            }
            else{
                String query1 =String.format(" insert into \"order\" (user_id,date,number_order) values\n" +
                                "                    (%d,'%s',%d)",Service.order.getUserId(),Service.order.getDate(),
                        Service.order.getNumber());
                dbHandler.executeUpdate(query1);
                String maxOrderId = "SELECT MAX(order_id) FROM \"order\"";
                ResultSet rs1 = dbHandler.insertQuery(maxOrderId);
                int id = 1;
                if(rs1.next()){
                    id = rs1.getInt(1);
                }
                String query3 = String.format("select si.id  \n" +
                        "from stock_items si \n" +
                        "inner join \"size\" s on s.id = si.\"size\" \n" +
                        "where si.product_id = %d and s.\"size\" = %d",product.getId(),
                        Integer.parseInt(comboSize.getValue()));
                ResultSet rs2 = dbHandler.insertQuery(query3);
                int idProduct = 1;
                if(rs2.next()){
                    idProduct = rs2.getInt(1);
                }
                String query2 = String.format("insert into order_items values \n" +
                        "(%d,%d,%d,%d)",id,idProduct,text,product.getPrice()*text);
                dbHandler.executeUpdate(query2);
                service.showAlert("Уведомление","Позиция добавлена",2);
                btnPozition.getScene().getWindow().hide();
                service.loadScene("SpisokOrder.fxml","Список заказов");
            }
        }
        rs.close();
    }
}
