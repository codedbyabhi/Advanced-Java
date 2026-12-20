package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.util.Scanner;

public class MovieTicketManagement {

	static Scanner sc = new Scanner(System.in);
	static String driver = "oracle.jdbc.OracleDriver";
	static String DBurl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String uName = "ghost";
	static String pwd = "your_password";

	// task 1 query
	static String sqlQuery1 = "update MovieSeatAvailability set available_seats=available_seats-1 where movie_id=? and available_seats>0";
	static String sqlQuery2 = "insert into MovieBookingDetails values(?,?,?,?,?)";

	// task 2 query
	static String sqlQuery3 = "select movie_name, available_seats from MovieSeatAvailability where movie_id=?";

	// task 3
	static String sqlQuery4 = "select payment_status from CustomerPayment where customer_id=? ";
	static String sqlQuery5 = "update MovieBookingDetails set status='Confirmed' where customer_id=?";
	static String sqlQuery6 = "update MovieSeatAvailability set available_seats=available_seats+1 where movie_id IN (select movie_id from MovieBookingDetails where customer_id=?)";

	// task 4

	static String sqlQuery7 = "select status,movie_id from MovieBookingDetails where booking_id=? and customer_id=?";

	static String sqlQuery8 = "delete from MovieBookingDetails where booking_id=? and customer_id=?";

	static String sqlQuery9 = "update MovieBookingDetails set status='Cancelled' where booking_id=? and customer_id=?";

	static String sqlQuery10 = "update MovieSeatAvailability set available_seats=available_seats+1 where movie_id=?";

	public Connection getCon() {
		Connection con = null;
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(DBurl, uName, pwd);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}

	public void bookTicket(String movieId, String customerId, int seatNumber) {
		try {
			Connection con = getCon();

			con.setAutoCommit(false);

			PreparedStatement pstmt1 = con.prepareStatement(sqlQuery1);
			pstmt1.setString(1, movieId);

			int rowCount1 = pstmt1.executeUpdate();
			if (rowCount1 == 0) {
				con.rollback();
				throw new RuntimeException("Invalid Movie ID");
			} else {
				Savepoint sp = con.setSavepoint();

				PreparedStatement pstmt2 = con.prepareStatement(sqlQuery2);

				System.out.println("Enter Booking id");
				String bid = sc.nextLine();
				String status = "Pending Payment";

				pstmt2.setString(1, bid);
				pstmt2.setString(2, movieId);
				pstmt2.setString(3, customerId);
				pstmt2.setInt(4, seatNumber);
				pstmt2.setString(5, status);

				int rowCount2 = pstmt2.executeUpdate();

				if (rowCount2 == 0) {
					con.rollback(sp);
					con.rollback();
					throw new RuntimeException("Booking failed");
				} else {
					con.commit();
					System.out.println("Booking Sucessfully");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void checkAvailability(String movieId) {
		try {
			Connection con = getCon();

			PreparedStatement pstmt = con.prepareStatement(sqlQuery3);

			pstmt.setString(1, movieId);

			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {
				System.out.println(rs.getString(1) + " -> Available seats : " + rs.getInt(2));
			} else {
				throw new RuntimeException("Movie Not Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void handlePayment() {
		try {
			Connection con = getCon();

			con.setAutoCommit(false);

			Savepoint sp = con.setSavepoint();

			PreparedStatement pstmt1 = con.prepareStatement(sqlQuery4);

			System.out.println("Enter Customer id");
			String cid = sc.nextLine();

			pstmt1.setString(1, cid);

			ResultSet rs1 = pstmt1.executeQuery();

			if (rs1.next()) {
				String status = rs1.getString("payment_status");

				if (status.equals("Success")) {
					PreparedStatement pstmt2 = con.prepareStatement(sqlQuery5);
					pstmt2.setString(1, cid);

					int rowCount1 = pstmt2.executeUpdate();
					if (rowCount1 == 1) {
						System.out.println("Update Successfully");
					} else {
						System.out.println("Not updated");
					}
					con.commit();

				} else {
					con.rollback(sp);
					PreparedStatement pstmt3 = con.prepareStatement(sqlQuery6);

					pstmt3.setString(1, cid);

					int RowCount2 = pstmt3.executeUpdate();
					if (RowCount2 == 1) {
						System.out.println("Seat Release");
						con.commit();
					} else {
						System.out.println("Seat Not Rleased");
						con.rollback();
					}
				}
			} else {
				System.out.println("Payment Record Not Found");
				con.rollback();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void cancelTicket(String bookingId, String customerId) {

		try {
			Connection con = getCon();
			con.setAutoCommit(false);

			PreparedStatement pstmt1 = con.prepareStatement(sqlQuery7);

			pstmt1.setString(1, bookingId);
			pstmt1.setString(2, customerId);

			ResultSet rs1 = pstmt1.executeQuery();

			if (rs1.next()) {
				String status = rs1.getString("status");
				String movieId = rs1.getString("movie_id");

				if (status.equalsIgnoreCase("Pending Payment")) {
					PreparedStatement pstmt2 = con.prepareStatement(sqlQuery8);

					pstmt2.setString(1, bookingId);
					pstmt2.setString(2, customerId);

					int rowCount1 = pstmt2.executeUpdate();

					if (rowCount1 == 1) {
						System.out.println("Booking Deleted Successfully");
						con.commit();
					} else {
						System.out.println("Booking Not Deleted");
						con.rollback();
					}
				} else if (status.equalsIgnoreCase("Confirmed")) {
					PreparedStatement pstmt3 = con.prepareStatement(sqlQuery9);

					pstmt3.setString(1, bookingId);
					pstmt3.setString(2, customerId);

					int rowCount2 = pstmt3.executeUpdate();

					if (rowCount2 == 1) {
						PreparedStatement pstmt4 = con.prepareStatement(sqlQuery10);

						pstmt4.setString(1, movieId);

						int rowCount3 = pstmt4.executeUpdate();

						if (rowCount3 == 1) {
							System.out.println("Ticket Cancelled Successfully");
							System.out.println("Seat Released Successfully");

							con.commit();
						} else {
							System.out.println("Seat Not Released");
							con.rollback();
						}
					} else {
						System.out.println("Booking Not Updated");
						con.rollback();
					}
				} else {
					System.out.println("Ticket Cannot Be Cancelled");
					con.rollback();
				}
			} else {
				System.out.println("Booking Record Not Found");
				con.rollback();
			}

			con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		MovieTicketManagement obj = new MovieTicketManagement();

		while (true) {
			System.out.println("\n1.Book Ticket  2.Check Seats  3.Payment  4.Cancel Ticket  5.Exit");
			System.out.println("Enter choice");
			int ch = Integer.parseInt(obj.sc.nextLine());

			switch (ch) {
			case 1:
				System.out.println("Enter movie id");
				String mid = obj.sc.nextLine();
				System.out.println("Enter customer id");
				String cid = obj.sc.nextLine();
				System.out.println("Enter seat number");
				int seat = Integer.parseInt(obj.sc.nextLine());
				obj.bookTicket(mid, cid, seat);
				break;
			case 2:
				System.out.println("Enter movie id");
				obj.checkAvailability(obj.sc.nextLine());
				break;
			case 3:
				obj.handlePayment();
				break;
			case 4:
				System.out.println("Enter booking id");
				String bid = obj.sc.nextLine();
				System.out.println("Enter customer id");
				String cid2 = obj.sc.nextLine();
				obj.cancelTicket(bid, cid2);
				break;
			case 5:
				System.out.println("Thanks for visit!!!");
				System.exit(0);
			default:
				System.out.println("Invalid input!!");
			}
		}
	}
}