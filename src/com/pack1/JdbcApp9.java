package com.pack1;

import java.sql.Connection;

public class JdbcApp9 {
	static String driver = "oracle.jdbc.OracleDriver";
	static String dbUrl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String dbUname = "ghost";
	static String dbPwd = "your_password";
	
	void meth1() {
		System.out.println("Initlizing the Connection Pool");
		ConnectionPool cp = new ConnectionPool(driver, dbUrl, dbUname, dbPwd);
		cp.con_Initialization();
		
		System.out.println("-----User1-----");
		Connection con1 = cp.con_Acquisition();
		System.out.println("After Assigning Connection object to User 1 : "+cp.v.size()+"\n");
		
		System.out.println("-----User2-----");
		Connection con2 = cp.con_Acquisition();
		System.out.println("After Assigning Connection object to User 2 : "+cp.v.size()+"\n");
		
		
		System.out.println("-----User3-----");
		Connection con3 = cp.con_Acquisition();
		System.out.println("After Assigning Connection object to User 3 : "+cp.v.size()+"\n");
		
		System.out.println("-----User4-----");
		Connection con4 = cp.con_Acquisition();
		System.out.println("After Assigning Connection object to User 4 : "+cp.v.size()+"\n");
		
		cp.con_Return(con1);
		cp.con_Return(con2);
		cp.con_Return(con3);
		cp.con_Return(con4);
	}
	public static void main(String[] args) {
		new JdbcApp9().meth1();
	}
}
