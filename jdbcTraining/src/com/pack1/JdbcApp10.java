package com.pack1;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.Scanner;

import javax.sql.RowSetMetaData;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class JdbcApp10 {
	
	static Scanner sc = new Scanner(System.in);
	static String driver = "oracle.jdbc.OracleDriver"; 
	static String dbUrl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String dbUname = "ghost";
	static String dbPwd = "your_password";
	
	String sqlQuery1 = "select efname, elname from employee where eid = ? ";
	
	void meth1() {
		try {
			Class.forName(driver);
			Connection con = DriverManager.getConnection(dbUrl, dbUname, dbPwd);
			
			DatabaseMetaData dbmd = con.getMetaData();
			System.out.println(dbmd.getDatabaseProductName());
			System.out.println(dbmd.getDatabaseProductVersion());
			System.out.println(dbmd.getDriverName());
			System.out.println(dbmd.supportsStoredProcedures());
			
			PreparedStatement pst = con.prepareStatement(sqlQuery1);
			ParameterMetaData pmd = pst.getParameterMetaData();
			System.out.println(pmd.getParameterCount());
			System.out.println(pmd.getParameterType(1));
			System.out.println(pmd.getParameterMode(1));
			System.out.println(pmd.isNullable(1));
			
			pst.setInt(1, 1);
			ResultSet rset = pst.executeQuery();
			
			ResultSetMetaData rs = rset.getMetaData();
			System.out.println(rs.getColumnCount());
			System.out.println(rs.getColumnName(1));
			System.out.println(rs.getColumnDisplaySize(1));
			System.out.println(rs.isAutoIncrement(1));
			
			RowSetFactory ros = RowSetProvider.newFactory();
			CachedRowSet crs = ros.createCachedRowSet();
			crs.setUrl(dbUrl);
			crs.setUsername(dbUname);
			crs.setPassword(dbPwd);
			crs.populate(rset);
			
			RowSetMetaData rsmd = (RowSetMetaData)crs.getMetaData();
			System.out.println(rsmd.getColumnCount());
			
			System.out.println(rsmd.getColumnClassName(1));
			System.out.println(rsmd.getColumnType(1));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		new JdbcApp10().meth1();
	}

}