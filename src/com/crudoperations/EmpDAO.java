package com.crudoperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class EmpDAO {

	String url="jdbc:mysql://localhost:3306/vcube";
	String userName="root";
	String password="yasaswa@1234";
	
	//CREATE
	public void addEmp(Employee emp) {
		String sql="insert into employ values (?,?,?)";
		
		try {
			Connection con=DriverManager.getConnection(url, userName, password);
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setInt(1, emp.getId());
			ps.setString(2, emp.getName());
			ps.setDouble(3, emp.getSalary());
			
			ps.executeUpdate(); 
			System.out.println("Employee inserted!");
			ps.close();
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		}
	//READ
	public void getEmployees() {
		String sql="select * from employ";
		try {
			Connection con=DriverManager.getConnection(url, userName, password);
			Statement stmt=con.createStatement();
			ResultSet rs=stmt.executeQuery(sql);
			while(rs.next()) {
				System.out.println(rs.getInt("id")+" "+
			rs.getString("name")+" "+
						rs.getDouble("salary"));
			}
			rs.close();
			stmt.close();
			con.close();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}
	//UPDATE
	public void updateSal(int id,double sal) {
		String sql="update employ set salary=? where id=?";
		try {
			Connection con=DriverManager.getConnection(url,userName,password);
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setDouble(1, sal);
			ps.setInt(2,id);
			
			int rows=ps.executeUpdate();
			if(rows>0) {
				System.out.println("Salary updated");
			}else {
				System.out.println("Employee not found");
			}
			ps.close();
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	//DELETE
	public void deleteEmp(int id) {
		String sql="DELETE FROM EMPLOY WHERE ID=?";
		try {
			Connection con=DriverManager.getConnection(url,userName,password);
			PreparedStatement ps=con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.executeUpdate();
			System.out.println("Employee Deleted");
			ps.close();
			con.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
