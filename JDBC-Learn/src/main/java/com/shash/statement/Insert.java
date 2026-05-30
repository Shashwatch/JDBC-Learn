package com.shash.statement;
import java.sql.*;

public class Insert {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/DB1";
    private static final String username = "root";
    private static final String password = "root";

    public static void main(String[]args){

        try{
            Connection conn = DriverManager.getConnection(url,username,password);
            Statement statement = conn.createStatement();
            String query = "Insert into students(name,age,marks) values ('Shashwat', 25,77.25)";
            statement.executeUpdate(query);
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
