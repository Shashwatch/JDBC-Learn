package com.shash.statement;
import java.sql.*;

public class Update {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/DB1";
    private static final String username = "root";
    private static final String password = "root";

    public static void main(String [] args){
        try{
            Connection conn = DriverManager.getConnection(url,username,password);
            Statement statement = conn.createStatement();
            String query = "Update students set marks = 85.5 where id = 1";
            int request = statement.executeUpdate(query);
            System.out.println(request);

        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
