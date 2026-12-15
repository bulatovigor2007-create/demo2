package com.example.demo2;

import java.sql.*;

public class DBHandler {
    public Connection connection;
    public void DBConnection() throws Exception {
        try {
            Class.forName("org.postgresql.Driver");
            String url = "jdbc:postgresql://localhost:5432/postgres";
            String user = "postgres";
            String password = "123";
            connection = DriverManager.getConnection(url,user,password);
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e);
        }
    }

    public ResultSet insertQuery(String query) throws SQLException {
        if(connection == null || connection.isClosed()){
            System.out.println("Ошибка запроса");
            return null;
        }
        PreparedStatement stmt = connection.prepareStatement(query);
        return stmt.executeQuery();
    }
    public int executeUpdate(String query) throws SQLException {
        PreparedStatement stmt = connection.prepareStatement(query);
        return stmt.executeUpdate();
    }
}
