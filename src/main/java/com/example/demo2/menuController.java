package com.example.demo2;

import Model.Product;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;

import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;

public class menuController {
    @FXML
    private Label txtRole;
    @FXML
    private ListView<Node> listView;
    @FXML
    private Label txtFIO;
    @FXML
    private Button btnExit;
    @FXML
    private TextField searchText;
    @FXML
    private ComboBox<String> sortCombo;
    @FXML
    private ComboBox<String> filtrCombo;
    @FXML
    private Button btnOrder;
    @FXML
    private Button btnKorzina;

    ArrayList<Product> arrayList = new ArrayList<>();
    ArrayList<Product> productList = new ArrayList<>();
    DBHandler dbHandler = new DBHandler();
    Service service = new Service();

    public void initialize() throws Exception {
        loadSort();
        loadFiltr();
        Role();
        loadProduct();
        loadProductInLV();
    }

    private void loadFiltr() throws Exception {
        filtrCombo.getItems().add("Все категории");
        String query = "select distinct(p.podcategory)\n" +
                "from podcategory p  \n" +
                "order by p.podcategory ";
        dbHandler.DBConnection();
        ResultSet rs = dbHandler.insertQuery(query);
        while(rs.next()){
            filtrCombo.getItems().add(rs.getString("podcategory"));
        }
        filtrCombo.getSelectionModel().selectFirst();
        rs.close();
    }

    private void loadSort() {
        sortCombo.getItems().addAll("Без сортировки",
                "По убыванию цены",
                "По возрастанию цены");
        sortCombo.getSelectionModel().selectFirst();
    }

    private void loadProductInLV() throws Exception {
        listView.getItems().clear();
        for(Product p : productList){
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Card.fxml"));
            Node root = fxmlLoader.load();
            cardController controller = fxmlLoader.getController();
            if(p.getQuantity()<=3){
                root.setStyle("-fx-background-color: #ff8080;");
            }
            String query = String.format("select si.product_id \n" +
                    "from \"order\" o\n" +
                    "inner join order_items oi on o.order_id = oi.order_id \n" +
                    "inner join stock_items si on si.id = oi.stock_items_id \n" +
                    "where o.date>=date_trunc('month',current_date) and \n" +
                    "o.date<date_trunc('month',current_date +interval '1 month') and si.product_id = %d",p.getId());
            ResultSet rs = dbHandler.insertQuery(query);
            if(rs.next()){
                p.setPrice((int) (p.getPrice()*1));
            }
            else{
                p.setPrice((int) (p.getPrice()*0.75));
            }



            controller.setCard(p);
            listView.getItems().add(root);


        }
    }

    private void loadProduct() throws Exception {
        dbHandler.DBConnection();
        String query = "select p2.id, product_name,m.manufacturer,description,composition,price,p.podcategory,c.category,img,sum(s.quantity) as sm\n" +
                "                from product p2 \n" +
                "                inner join manufacturer m on p2.manufacturer = m.id\n" +
                "                inner join podcategory p on p2.podcategory = p.id\n" +
                "                inner join \"category.csv\" c  on p.category = c.id\n" +
                "                inner join stock_items s on p2.id = s.product_id\n" +
                "                group by p2.id,m.manufacturer,p.podcategory,c.category";
        ResultSet rs = dbHandler.insertQuery(query);
        loadArray(rs);
    }

    private void loadArray(ResultSet rs) throws SQLException {
        arrayList.clear();
        while(rs.next()){
            arrayList.add(new Product(
                    rs.getInt("id"),
                    rs.getString("product_name"),
                    rs.getString("manufacturer"),
                    rs.getString("description"),
                    rs.getString("composition"),
                    rs.getInt("price"),
                    rs.getString("podcategory"),
                    rs.getString("category"),
                    rs.getString("img"),
                    rs.getInt("sm")));
        }
        productList = new ArrayList<>(arrayList);
        rs.close();
    }

    private void Role() {
        btnKorzina.setVisible(false);
        sortCombo.setVisible(false);
        filtrCombo.setVisible(false);
        searchText.setVisible(false);
        if(Service.user == null){
            txtRole.setText("Гость");
            txtFIO.setVisible(false);
            btnOrder.setVisible(false);

        }
        else {
            if(Service.user.getRole().equals("Авторизованный пользователь")){
                sortCombo.setVisible(true);
                filtrCombo.setVisible(true);
                searchText.setVisible(true);
                btnKorzina.setVisible(true);
                btnOrder.setVisible(false);
            }
            else{
                searchText.setVisible(true);
                btnOrder.setVisible(true);
            }
            String role = Service.user.getRole();
            String full_name = Service.user.getFull_name();
            txtRole.setText(role);
            txtFIO.setText(full_name);
        }
    }


    public void onExit(ActionEvent actionEvent) throws IOException {
        Service.user = null;
        service.loadScene("hello-view.fxml","Авторизация");
        btnExit.getScene().getWindow().hide();
    }

    public void onSort(ActionEvent actionEvent) throws Exception {
        loadSortAndFiltrAndSearch();
    }

    private void loadSortAndFiltrAndSearch() throws Exception {
        String q = searchText.getText().trim();
        String query = String.format("select p.id,product_name,m.manufacturer,description,composition,price,p2.podcategory,cc.category,img,sum(si.quantity) as sm\n" +
                        "from product p \n" +
                        "inner join stock_items si on si.product_id = p.id \n" +
                        "inner join manufacturer m on m.id = p.manufacturer \n" +
                        "inner join podcategory p2 on p.podcategory = p2.id\n" +
                        "inner join \"category.csv\" cc on p2.category = cc.id\n" +
                        "where p.product_name ilike '%%%s%%' or  p.description ilike '%%%s%%'  \n" +
                        "group by p.id,m.manufacturer,p2.podcategory,cc.category",
                q,q,q,q,q,q);
        ResultSet rs = dbHandler.insertQuery(query);
        loadArray(rs);

        String filtr = filtrCombo.getValue();
        if(filtr!=null && !filtr.equals("Все категории")){
            productList.clear();
            for(Product p : arrayList){
                if(p.getPodcategory().equals(filtr)){
                    productList.add(p);
                }
            }
        }
        String sort = sortCombo.getValue();
        if(sort.equals("По убыванию цены")){
            productList.sort(Comparator.comparingInt(Product::getPrice).reversed());
        }
        if (sort.equals("По возрастанию цены")){
            productList.sort(Comparator.comparingInt(Product::getPrice));
        }
        loadProductInLV();

    }

    public void onSearch(KeyEvent keyEvent) throws Exception {
        loadSortAndFiltrAndSearch();
    }

    public void onFiltr(ActionEvent actionEvent) throws Exception {
        loadSortAndFiltrAndSearch();
    }

    public void onClick(MouseEvent mouseEvent) throws IOException {
        if(Service.user == null){
            service.showAlert("Нельзя","Нет прав",1);
        }
        else if(mouseEvent.getClickCount()>1) {
            int index = listView.getSelectionModel().getSelectedIndex();
            if (index>=0) {
                Service.product = productList.get(index);
                listView.getScene().getWindow().hide();
                service.loadScene("ProductView.fxml","Просмотр");
            }
        }

    }

    public void onOrder(ActionEvent actionEvent) throws IOException {
        btnOrder.getScene().getWindow().hide();
        service.loadScene("Order.fxml","Список Заказов");
    }

    public void onKorzina(ActionEvent actionEvent) throws IOException {
        btnKorzina.getScene().getWindow().hide();
        service.loadScene("korzina.fxml","Корзина");
    }
}
