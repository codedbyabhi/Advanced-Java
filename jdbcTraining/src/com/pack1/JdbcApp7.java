package com.pack1;

import java.awt.Window.Type;
import java.sql.CallableStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;
import java.util.Scanner;

public class JdbcApp7 {

	static Scanner sc = new Scanner(System.in);
	static String driver = "oracle.jdbc.OracleDriver";
	static String DBurl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String DBuname = "ghost";
	static String DBpwd = "your_password";

	public void meth1() {

		try {
			Class.forName(driver);
			Connection con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
			CallableStatement cs = con.prepareCall("{call insertEmpData(?,?,?,?,?)}");
			
			System.out.println("Enter EmpId : ");
			String id = sc.nextLine();
			System.out.println("Enter EmpName : ");
			String name = sc.nextLine();
			System.out.println("Enter EmpDesg : ");
			String edesg = sc.nextLine();
			System.out.println("Enter EmpBase Sal : ");
			int ebsal = Integer.parseInt(sc.nextLine());
			float etsal = (float) (ebsal+(ebsal*0.35)+(ebsal*0.10));
			
			cs.setString(1, id);
			cs.setString(2, name);
			cs.setString(3, edesg);
			cs.setInt(4, ebsal);
			cs.setFloat(5, etsal);
			
			boolean flag = cs.execute();
			System.out.println("flag ---> "+flag+" ("+cs.getUpdateCount()+")");
			System.out.println("Data Inserted!!!");
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void meth2() {
		
		System.out.println("Retrive the Data\n");
		
		try {
			Class.forName(driver);
			Connection con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
			CallableStatement cs = con.prepareCall("{call reteriveEmpData(?,?,?,?,?)}");
			
			System.out.println("Enter Employee ID : ");
			String id = sc.nextLine();
			cs.setString(1, id);
		
			cs.registerOutParameter(2,Types.VARCHAR);
			cs.registerOutParameter(3,Types.VARCHAR);
			cs.registerOutParameter(4,Types.INTEGER);
			cs.registerOutParameter(5,Types.FLOAT);
			
			cs.execute();
			
			System.out.println("-----Employee Data-----\n");
			System.out.println("Employee Id :- "+id);
			System.out.println("Employee Name :- "+cs.getString(2));
			System.out.println("Employee Desg :- "+cs.getString(3));
			System.out.println("Base Salary :- "+cs.getInt(4));
			System.out.println("Total Salary :- "+cs.getFloat(5));
				
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	public void meth3() {
		
		System.out.println("Retrive the Data By using Function");
		try {
			Class.forName(driver);
			Connection con = DriverManager.getConnection(DBurl, DBuname, DBpwd);
			CallableStatement cs = con.prepareCall("{call ?:= reteriveTsal(?)}");
			
			System.out.println("Enter Employee ID : ");
			String id = sc.nextLine();
			cs.setString(2, id);
			
			cs.registerOutParameter(1, Types.FLOAT);
			cs.execute();
			
			System.out.println("Employee Id : "+id+" Total Salary is "+cs.getFloat(1));
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		JdbcApp7 obj = new JdbcApp7();
//		obj.meth1();
//		obj.meth2();
		obj.meth3();
	}

}
