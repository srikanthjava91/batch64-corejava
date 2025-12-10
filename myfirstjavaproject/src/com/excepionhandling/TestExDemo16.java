package com.excepionhandling;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

//WAP to connect DB from Java program..
//SQL : Oracle, MYSQl, SQLSERVER ....

public class TestExDemo16 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println("main method strated ");

//		Step1 : Loading the Driver class 
		Class.forName("com.mysql.cj.jdbc.Driver");// Unhandled exception type ClassNotFoundException
		System.out.println(" Driver class has been loaded Successfully.");

//		Step2 : Establish the Connection 
//		getConnection() : Attempts to establish a connection to the given database URL.
//		Connection interface: A connection (session) with a specific database. 
//		SQL statements are executed and results are returned within the context of a connection.
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sbdata", "root1", "root");

//		Step3 : Create a Statement or PreparedStatement 
//		Creates a Statement object for sending SQL statements to the database.
		Statement stmt = con.createStatement();

//		Step4 : Create a ResultSet 
		String sql = "select * from students";
		ResultSet rs = stmt.executeQuery(sql);

		while (rs.next()) {
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getString(3));
			System.out.println(rs.getString(4));
			System.out.println("*****************************");
		}

//		Step5 : Close all Resources 
		rs.close();
		stmt.close();
		con.close();

	}
}
