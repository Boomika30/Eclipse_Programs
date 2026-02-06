package com.demojdbc;

import java.sql.Connection;
import java.sql.DriverManager;
 /** import java.sql.PreparedStatement; **/
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
	private static String driver = "com.mysql.cj.jdbc.Driver";
	private static String url = "jdbc:mysql://localhost:3306/student";
	private static String username = "root";
	private static String password = "12345";
	/** private static String insert_query = "insert into class_a values(?, ?, ?, ?)"; **/
	private static String select_query = "Select * from class_a";
	
	public static void main(String[] args) throws Exception {
		Class.forName(driver);
		Connection connection = DriverManager.getConnection(url, username, password);
		
	/**	PreparedStatement preparedStatement = connection.prepareStatement(insert_query);
		preparedStatement.setInt(1, 6);
		preparedStatement.setString(2, "Kavi");
		preparedStatement.setInt(3, 22);
		preparedStatement.setDouble(4, 91);
		preparedStatement.execute(); **/
		
		Statement statement = connection.createStatement();
		ResultSet resultSet = statement.executeQuery(select_query);
		
		while (resultSet.next()) {
			System.out.println("Id : " + resultSet.getInt("Id"));
			System.out.println("Name : " + resultSet.getString("Name"));
			System.out.println("Age : " + resultSet.getInt("Age"));
			System.out.println("Marks : " + resultSet.getDouble("Marks"));
			System.out.println("-----------------------------------------------------------------------------");
		}
		
		connection.close();		
	}
}
