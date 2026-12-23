package com.pack1;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JdbcApp11{
	static String driver="oracle.jdbc.OracleDriver";
	static String dbUrl="jdbc:oracle:thin:@localhost:1521:FREE";
	static String uName="ghost";
	static String pwd="your_password";
	
	String sqlQuery1="insert into mydata values(?,?)";
	String sqlQuery2="select PIC_DATA from mydata where ID=?";
	
	String sqlQuery3="insert into mydata2 values(?,?)";
	String sqlQuery4="select FILE_DATA from mydata2 where ID=?";
	
	public Connection getCon(){
		Connection con=null;
		try{
			Class.forName(driver);
			con=DriverManager.getConnection(dbUrl, uName, pwd);
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return con;
	}
	
	public void meth1(){
		
		try{
			Connection con=getCon();
			PreparedStatement pstmt1=con.prepareStatement(sqlQuery1);
			pstmt1.setString(1, "101");
			FileInputStream fis=new FileInputStream("C:\\This PC\\NareshIT\\AdvanceJava\\Data\\ByteStreamVsCharacterStreamInJava.png");
			pstmt1.setBlob(2, fis,fis.available());
			int rowCount=pstmt1.executeUpdate();
			if(rowCount==0){
				throw new RuntimeException("not inserted");
			}
			else{
				System.out.println(" data Inserted in databse");
			}			
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	
	void meth2(){
		
		try{
			Connection con=getCon();
			PreparedStatement pstmt2=con.prepareStatement(sqlQuery2);
			pstmt2.setString(1, "101");
			
			ResultSet rs=pstmt2.executeQuery();
			FileOutputStream fos=new FileOutputStream("C:\\This PC\\NareshIT\\AdvanceJava\\Data\\photo.png");
			if(rs.next()){
				Blob b=rs.getBlob(1);
				byte [] arr=b.getBytes(1, (int) b.length());
				fos.write(arr);
				System.out.println("Image data retrive from database");
			}
			else{
				System.out.println("Retrive failed");
			}
			fos.close();
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	
	void meth3(){
		
		try{
			Connection con=getCon();
			PreparedStatement pstmt3=con.prepareStatement(sqlQuery3);
			pstmt3.setString(1, "101");
			
			FileReader fr=new FileReader("C:\\This PC\\NareshIT\\AdvanceJava\\Data\\Data.txt");
			pstmt3.setClob(2, fr);
			
			int RowCount3=pstmt3.executeUpdate();
			if(RowCount3==0){
				throw new RuntimeException("File not Inserted");
			}
			else{
				System.out.println("File inserted");
			}
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	
	void meth4(){
		
		try{
			Connection con=getCon();
			PreparedStatement pstmt4=con.prepareStatement(sqlQuery4);
			pstmt4.setString(1, "101");
			ResultSet rs=pstmt4.executeQuery();
			if(rs.next()){
				Clob b=rs.getClob(1);
				Reader data=b.getCharacterStream();
				BufferedReader br=new BufferedReader(data);
				FileWriter fw = new FileWriter("C:\\This PC\\NareshIT\\AdvanceJava\\Data\\Data1.txt");
				String line;
				while((line=br.readLine())!=null){
					fw.write(line);
					fw.write("\n");
				}
				br.close();
				fw.close();
				System.out.println("Clob data retrive");
			}
			else{
				System.out.println("not retrive ");
			}
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		JdbcApp11 obj= new JdbcApp11();
//		obj.meth1();
//		obj.meth2();
//		obj.meth3();
		obj.meth4();
		
	}
}