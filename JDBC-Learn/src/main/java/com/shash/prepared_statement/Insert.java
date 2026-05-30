package com.shash.prepared_statement;

import java.sql.*;

public class Insert {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/DB1";
    private static final String username = "root";
    private static final String password = "root";

    public static void main(String[]args){

        try{
            Connection conn = DriverManager.getConnection(url,username,password);
            String query = "Insert into students(name,age,marks) values (?,?,?)";
            PreparedStatement preparedStatement = conn.prepareStatement(query);
            preparedStatement.setString(1,"Raman");
            preparedStatement.setInt(2,21);
            preparedStatement.setDouble(3,89.25);

            preparedStatement.executeUpdate();
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
