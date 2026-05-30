package com.shash.statement;
import java.sql.*;
public class Select
{
    private static final String url = "jdbc:mysql://127.0.0.1:3306/DB1";
    private static final String username = "root";
    private static final String password = "root";
    public static void main( String[] args ) {

        //Loading Driver (Not need with modern JAVA or SQL)
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }


        try{
            Connection conn = DriverManager.getConnection(url,username,password);
            Statement statement = conn.createStatement();
            String query = "SELECT * FROM students";
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                double marks = resultSet.getDouble("marks");
                System.out.println("ID : " + id);
                System.out.println("Name : " + name);
                System.out.println("Age : " + age);
                System.out.println("Marks : " + marks);
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
