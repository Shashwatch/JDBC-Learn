package com.shash.prepared_statement;

import java.sql.*;

public class Update {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/DB1";
    private static final String username = "root";
    private static final String password = "root";

    public static void main(String [] args){
        try{
            Connection conn = DriverManager.getConnection(url,username,password);
            String query = "Update students set marks = ? where id = ?";
            PreparedStatement preparedStatement = conn.prepareStatement(query);
            preparedStatement.setDouble(1,55.25);
            preparedStatement.setInt(2,1);
            int request = preparedStatement.executeUpdate();
            System.out.println(request);

        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
