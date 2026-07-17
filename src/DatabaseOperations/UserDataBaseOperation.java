package DatabaseOperations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import DatabaseConnect.DataBaseConnect;
import Entities.Book;
import Entities.Users;

public class UserDataBaseOperation {
	
	
	
	public int addData(Users user) {
		

		    Connection con = null;
		    PreparedStatement stmt = null;

		    try {

		        con = DataBaseConnect.getconnect();

		        stmt = con.prepareStatement(
		                "insert into Users(name,email,role,phone) values(?,?,?,?)");

		        stmt.setString(1, user.getName());
		        stmt.setString(2, user.getEmail());
		        stmt.setString(3, user.getRole().toString().toLowerCase());
		        stmt.setString(4, user.getPhone());

		        return stmt.executeUpdate();

		    } catch (Exception e) {
		        e.printStackTrace();
		    } finally {
		        try {
					DataBaseConnect.CloseConnection(con, stmt);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		    }

		    return 0;
	}
	
	
	public int updateUser(int id,String column,Object value){
    	
		Connection con = null;
		PreparedStatement stmt = null;
		try {
			con = DataBaseConnect.getconnect();
		    stmt = con.prepareStatement("update Users set "+column+"=? where user_id=?");
			
			stmt.setObject(1,value);
			stmt.setInt(2,id);
			
			return stmt.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
	        try {
				DataBaseConnect.CloseConnection(con, stmt);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }
       return 0;
	}
	
	
	
	public ResultSet viewUser(int userId)
	{
		Connection con = null;
		PreparedStatement stmt = null;
		 try {
			 
			con = DataBaseConnect.getconnect();
		    stmt = con.prepareStatement("select * from Users where user_id=?");
			
			
			stmt.setInt(1,userId);
			
			ResultSet result = stmt.executeQuery();
			
			return result;
			
			
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		 }
		return null;
		
	}
	
	
	public ResultSet viewAllUser()
	{
		Connection con = null;
		PreparedStatement stmt = null;
		 try {
			 
			con = DataBaseConnect.getconnect();
			stmt = con.prepareStatement("select * from Users");
			
			
			ResultSet result = stmt.executeQuery();
			
			return result;
			
			
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		 }
		return null;
		
	}
	
}
