package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class JdbcApp12 {

	static String driver = "oracle.jdbc.OracleDriver";
	static String dbUrl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String dbUname = "ghost";
	static String dbPWd = "your_password";
	Scanner sc = new Scanner(System.in);

	String sqlQuery1 = "insert into emp11 values(?,?)";
	String sqlQuery2 = "insert into pro11 values(?,?)";

	public Connection getCon() {

		Connection con = null;
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(dbUrl, dbUname, dbPWd);
			System.out.println("Connection created!!!");
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}

	void meth1() {
		System.out.println("Implementing Batch Processing on Statement");

		try {
			Connection con = getCon();
			Statement stm = con.createStatement();
			System.out.println("How many Queries you want to add to the Batch");
			int no_ofQuery = Integer.parseInt(sc.nextLine());

			for (int i = 1; i <= no_ofQuery; i++) {

				System.out.println("Enter " + i + " query");
				stm.addBatch(sc.nextLine());
			}
			System.out.println("All " + no_ofQuery + " added to the batch");
			int[] arr = stm.executeBatch();
			for (int data : arr) {
				System.out.println("*****" + data + "*****");
				stm.clearBatch();
			}

		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	void meth2() {
		System.out.println("Implemetnting Batch Processign on PrepareStatement");
		try {
			Connection con = getCon();
			PreparedStatement pst = con.prepareStatement(sqlQuery1);

			System.out.println("Enter how many Id's Inserted");
			int no_ofIds = Integer.parseInt(sc.nextLine());

			for (int i = 1; i <= no_ofIds; i++) {
				System.out.println("Enter " + i + " query");
				System.out.println("Enter EID : ");
				String eId = sc.nextLine();

				System.out.println("Enter Ename : ");
				String eName = sc.nextLine();

				pst.setString(1, eId);
				pst.setString(2, eName);

				pst.addBatch();

			}
			System.out.println("All " + no_ofIds + " added to the batch");
			int[] arr = pst.executeBatch();

			for (int data : arr) {
				System.out.println("******" + data + "******");
				pst.clearBatch();
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	void meth3() {
		System.out.println("Implemetnting Batch Processign on PrepareStatement");
		try {
			Connection con = getCon();
			PreparedStatement pst = con.prepareStatement(sqlQuery2);

			System.out.println("Enter how many Id's Inserted");
			int no_ofIds = Integer.parseInt(sc.nextLine());

			for (int i = 1; i <= no_ofIds; i++) {
				System.out.println("Enter " + i + " query");
				System.out.println("Enter PID : ");
				String pId = sc.nextLine();

				System.out.println("Enter Pname : ");
				String pName = sc.nextLine();

				pst.setString(1, pId);
				pst.setString(2, pName);

				pst.addBatch();

			}
			System.out.println("All " + no_ofIds + " added to the batch");
			int[] arr = pst.executeBatch();

			for (int data : arr) {
				System.out.println("******" + data + "******");
				pst.clearBatch();
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		JdbcApp12 obj = new JdbcApp12();
//		obj.meth1();
//		obj.meth2();
		obj.meth3();
	}

}
