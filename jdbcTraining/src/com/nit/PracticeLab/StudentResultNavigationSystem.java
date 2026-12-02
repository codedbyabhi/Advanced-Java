package com.nit.PracticeLab;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class StudentResultNavigationSystem {

	static Scanner sc = new Scanner(System.in);
	static String driver = "oracle.jdbc.OracleDriver";
	static String DBurl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String uname = "ghost";
	static String pwd = "luffy";

	public Connection getConn() {

		Connection con = null;
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(DBurl, uname, pwd);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}

	public void displayStudent() {

		Connection con = getConn();
		try {
			Statement stm = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			ResultSet rs = stm.executeQuery("select * from student_db");

			while (rs.next()) {
				System.out
						.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getDouble(4));
			}
			System.out.println("------------------------------------------------------------------------");
			System.out.println("First Row");
			rs.first();
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getDouble(4));
			System.out.println("------------------------------------------------------------------------");

			System.out.println("Last Row");
			rs.last();
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getDouble(4));
			System.out.println("------------------------------------------------------------------------");

			System.out.println("4th row using absolute.");
			rs.absolute(4);
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getDouble(4));
			System.out.println("------------------------------------------------------------------------");

			System.out.println("Display 2nd record the end using absolute(-2)");
			rs.absolute(-2);
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getDouble(4));
			System.out.println("------------------------------------------------------------------------");

			System.out.println("Move forward by 2 records using relative(2)");
			rs.relative(1);
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getDouble(4));
			System.out.println("------------------------------------------------------------------------");
			
			System.out.println("Move Backward by 1 record using relative");
			rs.relative(-1);
			System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getDouble(4));
			System.out.println("------------------------------------------------------------------------");
			
			System.out.println("cursor status using isFirst(), isLast(), isBeforeFirst(), and isAfterLast()");
			System.out.println(rs.isFirst() + " " + rs.isLast() + " " + rs.isBeforeFirst() + " " + rs.isAfterLast());
			System.out.println("------------------------------------------------------------------------");
			
			rs.afterLast();
			System.out.println(rs.isAfterLast());
			System.out.println("------------------------------------------------------------------------");
			
			rs.getRow();
			System.out.println(rs.getRow());
			System.out.println("------------------------------------------------------------------------");
			
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		StudentResultNavigationSystem obj = new StudentResultNavigationSystem();
		obj.displayStudent();
	}
}
