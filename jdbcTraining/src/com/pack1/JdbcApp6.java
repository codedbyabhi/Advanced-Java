package com.pack1;

import java.util.Scanner;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class JdbcApp6 {

	static Scanner sc = new Scanner(System.in);
	static String driver = "oracle.jdbc.OracleDriver"; // In RowSet dont need to use driver.
	static String DBurl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String uname = "ghost";
	static String pwd = "your_password";

	public void meth1() {

		System.out.println("Implementing JdbcRowSet \n");

		try {
			RowSetFactory rsf = RowSetProvider.newFactory();
			JdbcRowSet jrs = rsf.createJdbcRowSet();

			jrs.setUrl(DBurl);
			jrs.setUsername(uname);
			jrs.setPassword(pwd);

			jrs.setCommand("select * from employee");

			jrs.execute();
			jrs.afterLast();
			while (jrs.previous()) {

				System.out.println(jrs.getString(1) + " " + jrs.getString(2) + " " + jrs.getString(3) + " "
						+ jrs.getInt(4) + " " + jrs.getString(5) + "\n");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void meth2() {
		System.out.println("Implementing CachedRowSet \n");

		try {
			RowSetFactory rsf = RowSetProvider.newFactory();
			CachedRowSet crs = rsf.createCachedRowSet();
			crs.setUrl(DBurl);
			crs.setUsername(uname);
			crs.setPassword(pwd);

			crs.setCommand("select * from employee");
			crs.execute();

			System.out.println("Enter Employee id : ");
			String id = sc.nextLine();

			System.out.println("Enter new Salary : ");
			int salary = Integer.parseInt(sc.nextLine());

			while (crs.next()) {
				if (id.equals(crs.getString(1))) {

					crs.updateInt(4, salary);
					crs.updateRow();
					crs.acceptChanges();

					System.out.println("Data updated successfully!!!");
					break;
				} else {
					System.out.println("\nEmployee ID not found!");

				}
			}

			System.out.println("Do you want to view Data [Y/N]");
			char choice = sc.nextLine().charAt(0);

			if (choice == 'Y' || choice == 'y') {
				crs.execute();
				System.out.println("\n--- Employee Table Data ---");
				while (crs.next()) {
					System.out.println(crs.getString(1) + "  " + crs.getString(2) + "  " + crs.getString(3) + "  "
							+ crs.getInt(4) + "  " + crs.getString(5));
				}

			} else {
				System.out.println("Thankyou");
				System.exit(0);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void main(String[] args) {
		JdbcApp6 obj = new JdbcApp6();
		
		System.out.println("1. By Implementing JdbcRowSet.\n2. By Implementing CachedRowSet.\n3. Exit.");
		int choice = Integer.parseInt(sc.nextLine());
		switch (choice) {

		case 1 -> {
			obj.meth1();
		}
		case 2 -> {
			obj.meth2();
		}
		case 3 ->{
			System.out.println("Thankyou");
			System.exit(0);
		}
		default -> {
			System.out.println("Invalid input");
		}

		}
	}
}
