package com.emp.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.emp.Bean.EmpBean;

public class AddEmpDAO {
	
	public int insertData(EmpBean eb) {
		
		int rowCount=0;
		try {
			Connection con = DBConnect.getCon();
			PreparedStatement pst = con.prepareStatement("insert into employee values(?,?,?,?,?)");
			pst.setString(1, eb.getEmpId());
			pst.setString(2, eb.getEmpFName());
			pst.setString(3, eb.getEmpLName());
			pst.setInt(4, eb.getEmpSal());
			pst.setString(5, eb.getEmpAdd());
			
			rowCount = pst.executeUpdate();
			
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return rowCount;
	}

}
