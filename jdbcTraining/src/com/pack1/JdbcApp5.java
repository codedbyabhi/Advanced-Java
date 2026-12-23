package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class JdbcApp5 {

	static String driver = "oracle.jdbc.OracleDriver";
	static String DBurl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String uname = "ghost";
	static String pwd = "your_password";

	String sqlQuery1 = "select * from employee";
	String sqlQuery2 = "select eid, efname, esal from employee";

	static Scanner sc = new Scanner(System.in);

	Connection getConn() {

		Connection con = null;

		try {
			Class.forName(driver);
			con = DriverManager.getConnection(DBurl, uname, pwd);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}

	void meth1() {
		System.out.println(ResultSet.TYPE_FORWARD_ONLY); // 1003
		System.out.println(ResultSet.TYPE_SCROLL_INSENSITIVE); // 1004
		System.out.println(ResultSet.TYPE_SCROLL_SENSITIVE); // 1005

		System.out.println(ResultSet.CONCUR_READ_ONLY); // 1007
		System.out.println(ResultSet.CONCUR_UPDATABLE); // 1008
	}

	void meth2() {
		System.out.println("Implementing Scrollable ResultSet on Statement ===> ReadOnly\n");

		Connection con = getConn();
		try {

//			Statement stm = con.createStatement(1004,1007);
			Statement stm = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			ResultSet rs = stm.executeQuery(sqlQuery1);
			rs.afterLast();
			while (rs.previous()) {
				System.out.println(rs.getString(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getInt(4)
						+ " " + rs.getString(5));
			}
			System.out.println("---------------------------");

			while (rs.next()) {

				System.out.println(rs.getString(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getInt(4)
						+ " " + rs.getString(5));
			}
			System.out.println("---------------------------");

			rs.absolute(-5);
			System.out.println(rs.getString(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getInt(4)
					+ " " + rs.getString(5));
			System.out.println("---------------------------");
			rs.relative(3);
			System.out.println(rs.getString(1) + " " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getInt(4)
					+ " " + rs.getString(5));

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	void meth3() {
		System.out.println("Implementing Scrollable ResultSet on Statement ===> Updatable\n");

		Connection con = getConn();
		try {
			Statement stm = con.createStatement(1004, 1008);
			ResultSet rs = stm.executeQuery(sqlQuery2);

			while (rs.next()) {
				if ("104".equals(rs.getString(1))) {
					int targetRow = rs.getRow();

					System.out.println("Enter new salary for employee 104:");
					int newSal = Integer.parseInt(sc.nextLine().trim());

					rs.updateInt("esal", newSal);
					rs.updateRow();

					System.out.println("Data Updated!!!");
					System.out.println("Do you want to view [Y/N]");
					String input = sc.nextLine().trim();
					char choice = input.isEmpty() ? ' ' : input.charAt(0);
					switch (choice) {
					case 'Y', 'y' -> {
						rs.absolute(targetRow);
						System.out.println(rs.getString(2) + "===>" + rs.getInt(3));
					}
					case 'N', 'n' -> {
						System.out.println("Thenkyou....!");
						System.exit(0);
					}
					default -> System.out.println("Invalid Input");
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	void Exit() {
		System.out.println("Thankyou");
		System.exit(0);
	}

	public static void main(String[] args) {
		JdbcApp5 obj = new JdbcApp5();

		while(true) {
			System.out.println("Choose an option:");
			System.out.println("1. Show ResultSet constants");
			System.out.println("2. Scrollable Read-Only ResultSet");
			System.out.println("3. Scrollable Updatable ResultSet");
			System.out.println("4. Exit");
			int option = Integer.parseInt(sc.nextLine().trim());

		switch (option) {
		case 1 -> obj.meth1();
		case 2 -> obj.meth2();
		case 3 -> obj.meth3();
		case 4 -> obj.Exit();
		default -> System.out.println("Invalid option! Please enter 1, 2, or 3.");
		}
	  }
	}
}