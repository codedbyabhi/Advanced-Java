package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class JdbcApp13 {

	static String driver = "oracle.jdbc.OracleDriver";
	static String dbUrl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String dbUname = "ghost";
	static String dbPwd = "your_password";

	static Scanner sc = new Scanner(System.in);

	String sqlQuery1 = "select food_id, food_name, price from food order by food_id";
	String sqlQuery2 = "select price from food where food_id = ?";
	String sqlQuery3 = "select nvl(max(order_id), 0) + 1 from orders_db";
	String sqlQuery4 = "insert into orders_db(order_id, food_id, quantity, total_price) values(?, ?, ?, ?)";
	String sqlQuery5 = "select order_id, food_id, quantity, total_price from orders_db order by order_id";

	Connection getCon() {
		Connection con = null;
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(dbUrl, dbUname, dbPwd);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}

	void meth1() {

		try (Connection con = getCon();
				PreparedStatement pst = con.prepareStatement(sqlQuery1);
				ResultSet rs = pst.executeQuery()) {

			while (rs.next()) {
				System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	void meth2() {
		try (Connection con = getCon()) {

			System.out.println("Enter Food Id : ");
			int fId = Integer.parseInt(sc.nextLine().trim());
			System.out.println("Enter Quantity : ");
			int quantity = Integer.parseInt(sc.nextLine().trim());

			if (quantity <= 0) {
				System.out.println("Quantity must be greater than 0");
				return;
			}

			int price = 0;
			try (PreparedStatement pst2 = con.prepareStatement(sqlQuery2)) {
				pst2.setInt(1, fId);
				try (ResultSet rs1 = pst2.executeQuery()) {
					if (rs1.next()) {
						price = rs1.getInt(1);
					} else {
						System.out.println("Invalid Food ID!!");
						return;
					}
				}
			}

			int totalPrice = quantity * price;
			System.out.println("Food Price : " + price);
			System.out.println("Total Price : " + totalPrice);

			int oId = 1;
			try (PreparedStatement pst3 = con.prepareStatement(sqlQuery3); ResultSet rsId = pst3.executeQuery()) {
				if (rsId.next()) {
					oId = rsId.getInt(1);
				}
			}

			try (PreparedStatement pst4 = con.prepareStatement(sqlQuery4)) {
				pst4.setInt(1, oId);
				pst4.setInt(2, fId);
				pst4.setInt(3, quantity);
				pst4.setInt(4, totalPrice);

				int rowCount = pst4.executeUpdate();

				if (rowCount == 0) {
					throw new RuntimeException("Error");
				} else {
					System.out.println("Insertion Successfully... Order ID: " + oId);
				}
			}

			System.out.println("Do you want to view Order Details [Y/N]");
			char ch = sc.nextLine().charAt(0);

			switch (ch) {
			case 'Y', 'y' -> {
				PreparedStatement pst5 = con.prepareStatement(sqlQuery5);
				ResultSet rs2 = pst5.executeQuery();

				while (rs2.next()) {
					System.out.println(rs2.getInt(1) + " " + rs2.getInt(2) + " " + rs2.getInt(3) + " " + rs2.getInt(4));
				}

			}
			case 'N', 'n' -> System.out.println("ThankYou!!!");
			default -> System.out.println("Invalid Input");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		JdbcApp13 obj = new JdbcApp13();
		
		int num = sc.nextInt();
		switch(num){
			
		case 1 ->{obj.meth1();}
		
		case 2 ->{obj.meth2();}
		}
	}
}