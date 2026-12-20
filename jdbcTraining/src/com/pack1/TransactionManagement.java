package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.util.Scanner;

public class TransactionManagement {

	static Scanner sc = new Scanner(System.in);
	static String driver = "oracle.jdbc.OracleDriver";
	static String DBurl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String DBuname = "ghost";
	static String DBpwd = "your_password";

	String SqlQuery1 = "update bank_account set BALANCE = BALANCE-? where ACC_NO = ? and BALANCE>=?";
	String SqlQuery2 = "update bank_account set BALANCE = BALANCE+? where ACC_NO = ? ";
	String SqlQuery3 = "select * from bank_account where ACC_NO = ?";

	Connection getConn() {

		Connection con = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(DBurl, DBuname, DBpwd);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}

	public void display() {

		try {

			Connection con = getConn();
			System.out.println("Is AutoCommit enable : " + con.getAutoCommit());
			con.setAutoCommit(false);
			System.out.println("Is AutoCommit enable : " + con.getAutoCommit());

			PreparedStatement ps = con.prepareStatement(SqlQuery1);

			System.out.println("Enter Amount : ");
			int amount = Integer.parseInt(sc.nextLine());

			System.out.println("Enter Account No : ");
			int anum = Integer.parseInt(sc.nextLine());
			ps.setInt(1, amount);
			ps.setInt(2, anum);
			ps.setInt(3, amount);

			int rowCount = ps.executeUpdate();

			if (rowCount == 0) {
				con.rollback();
				throw new RuntimeException("Transaction Failed");
			} 
			else {
				Savepoint sp = con.setSavepoint();
				PreparedStatement ps2 = con.prepareStatement(SqlQuery2);

				System.out.println("Enter Account No, you want to Transfer : ");
				int anum1 = Integer.parseInt(sc.nextLine());

				ps2.setInt(1, amount);
				ps2.setInt(2, anum1);

				int rowCount2 = ps2.executeUpdate();
				if (rowCount2 == 0) {

					con.rollback(sp);
					con.commit();
					System.out.println("Transaction Failed");
				} 
				
				else {
					System.out.println("Transaction Completed.");
					con.commit();
					System.out.println("Do you want to View Data [Y/N]");
					char ch = sc.next().charAt(0);

					switch (ch) {

					case 'Y', 'y' -> {
						PreparedStatement ps3 = con.prepareStatement(SqlQuery3);
						ps3.setInt(1, anum1);

						ResultSet rs = ps3.executeQuery();

						while (rs.next()) {
							System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
						}

					}
					case 'N', 'n' -> {
						System.out.println("Thanks for visit!!");
					}
					default ->{System.out.println("Invalid input!!");}
					}
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		TransactionManagement obj = new TransactionManagement();
		obj.display();
	}
}