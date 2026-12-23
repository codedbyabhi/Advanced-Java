package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Vector;

public class ConnectionPool {
	private String driver, dbUrl, dbUname, dbPwd;

	Vector<Connection> v = new Vector<Connection>();

	public ConnectionPool(String driver, String dbUrl, String dbUname, String dbPwd) {

		this.driver = driver;
		this.dbUrl = dbUrl;
		this.dbUname = dbUname;
		this.dbPwd = dbPwd;
	}

	void con_Initialization() {

		System.out.println("Creating '5' Connection Object");
		System.out.println("Before : " + v.size());
		while (v.size() < 5) {
			
			try {
				Class.forName(driver);
				Connection con = DriverManager.getConnection(dbUrl, dbUname, dbPwd);
				v.addElement(con);

			} 
			catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	public Connection con_Acquisition() {

		System.out.println("Assigning a Connection Object");
		Connection con = null;
		con = v.get(0);
		v.remove(0);
		return con;
	}

	public void con_Return(Connection con) {
		System.out.println("Addint Connection Object to Vector");
		v.addElement(con);
		System.out.println("After adding the returned Connection");
		for (Object data : v) {
			System.out.println(data);

		}
	}
}
