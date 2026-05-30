package com.shash.prepared_statement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Delete {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/DB1";
    private static final String username = "root";
    private static final String password = "root";


    public static void main(String []args){

        try{
            Connection conn = DriverManager.getConnection(url,username,password);
            Statement statement = conn.createStatement();
            String query = "DELETE from students where id = 2";
            int request = statement.executeUpdate(query);
            System.out.println(request);
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
