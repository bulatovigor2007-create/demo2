package com.example.demo2;

import Model.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.ResultSet;

public class HelloController {
    @FXML
    private TextField txtlogin;
    @FXML
    private Button btnGuest;
    @FXML
    private Button btnvhod;
    DBHandler dbHandler = new DBHandler();
    Service service = new Service();



    public void onVhod(ActionEvent actionEvent) throws Exception {
        String login = txtlogin.getText().trim();
        if(login.isEmpty()){
            service.showAlert("Поле пусто","Напишите логин",0);
            return;
        }
        dbHandler.DBConnection();
        String query =String.format("select u.id,login,r.role,first_name,midle_name,last_name from \"user\" u \n" +
                "inner join \"role\" r on u.role_id = r.id\n" +
                "where u.login = '%s'",login);
        ResultSet rs = dbHandler.insertQuery(query);
        if (rs != null && rs.next()){
            int id =  rs.getInt("id");
            String logindb = rs.getString("login");
            String role = rs.getString("role");
            String firstName = rs.getString("first_name");
            String midleName = rs.getString("midle_name");
            String lastName = rs.getString("last_name");
            String full_name = firstName+" "+midleName+" "+lastName;
            User user = new User(id,role,full_name);
            Service.user = user;
            service.loadScene("menu.fxml","Меню");
            btnvhod.getScene().getWindow().hide();


        }
        else{
            service.showAlert("Ошибка","Неверный логин",1);
        }
    }

    public void onGuest(ActionEvent actionEvent) throws IOException {
        Service.user = null;
        service.loadScene("menu.fxml","Меню");
        btnGuest.getScene().getWindow().hide();
    }
}
