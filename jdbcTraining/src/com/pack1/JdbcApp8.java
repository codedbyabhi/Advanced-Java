package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;

public class JdbcApp8 {

	static String driver = "oracle.jdbc.OracleDriver";
	static String DBurl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String DBuname = "ghost";
	static String DBpwd = "your_password";

	String sqlQuery1 = "update trainseatavailability set AVAILABLE_SEATS = AVAILABLE_SEATS-1 where TRAIN_ID = ? and JOURNEY_DATE = ? and CLASS = ? and AVAILABLE_SEATS>0";
	String sqlQuery2 = "insert into bookingdetails values(?,?,?,?,?)";
	String sqlQuery3 = "select PAYMENT_STATUS from customerpayment where CUSTOMER_ID = ? ";
	String sqlQuery4 = "update bookingdetails set STATUS = 'Confirmed' where BOOKING_ID = ? ";

	public Connection getConn() {

		Connection con = null;
		
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
			System.out.println("Connection created!!!");
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}

	public void bookTicket() {

		System.out.println("Implementing Transaction Management\n");
		try {
			Connection con = getConn();
			System.out.println("Is AutoCommit is Enable : " + con.getAutoCommit());
			con.setAutoCommit(false);// Disabling the AUto-commit mode
			System.out.println("Is AutoCommit is Enable : " + con.getAutoCommit());
			
			PreparedStatement ps = con.prepareStatement(sqlQuery1);
			ps.setString(1, "12345");
			ps.setString(2, "2024-10-10");
			ps.setString(3, "Sleeper");
			
			int rowCount=ps.executeUpdate();
			if(rowCount==0) {
				throw new RuntimeException("Seat Not Locked!!!");
			}
			
			System.out.println("Seat Locked waiting for Payment Confirmation");
			Savepoint sp = con.setSavepoint();
			
			PreparedStatement ps1 = con.prepareStatement(sqlQuery2);
			ps1.setString(1, "B102");
			ps1.setString(2, "12345");
			ps1.setString(3, "C123");
			ps1.setInt(4, 15);
			ps1.setString(5, "Payment Pending");
			
			int rowCount1 = ps1.executeUpdate();
			if(rowCount1==0) {
				throw new RuntimeException("Booking Failed!!!");
			}
			
			System.out.println("Checking Payment Data........");
			
			
			PreparedStatement ps2 = con.prepareStatement(sqlQuery3);
			ps2.setString(1, "C123");
			ResultSet rs1 =  ps2.executeQuery();
			String status = "Failed";
			if(rs1.next()) {

				status=rs1.getString(1);
			}
			if(status.equals("pending")) {
				
				PreparedStatement ps3 = con.prepareStatement(sqlQuery4);
				ps3.setString(1, "B102");
				
				int rowCount2 =ps3.executeUpdate();
				if(rowCount2==0) {
					throw new RuntimeException("Critical Error!!!!");
				}
				
				System.out.println("Seat Confirmed!!!");
				System.out.println("Booking Done!!!!");
				con.commit();
			}
			else {
				System.out.println("Transaction Failed!!!");
				System.out.println("Rolling back to the last save point");
				con.rollback(sp);
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		JdbcApp8 obj = new JdbcApp8();
		obj.bookTicket();
	}

}
