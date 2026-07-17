package DatabaseOperations;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import DatabaseConnect.DataBaseConnect;
import Entities.Book;
import Entities.Book.Status;


public class BookDataBaseOperation {

    	
    	public int addData(Book book) {
    		
    		 Connection con = null;
    		 PreparedStatement stmt = null;
    		 
    		try{
    	    	
    	    con = DataBaseConnect.getconnect();
    	    stmt = con.prepareStatement("insert into Books(title, author, isbn, status, total_copies, available_copies) values(?,?,?,?,?,?)");
    	    	 
    		stmt.setString(1, book.getTitle());
    		stmt.setString(2, book.getAuthor() );
    		stmt.setString(3, book.getIsbn());
    		stmt.setString(4, book.getStatus().toString().toLowerCase());
    		stmt.setInt(5, book.getTotalCopies());
    		stmt.setInt(6, book.getAvailableCopies());
    		
    		return stmt.executeUpdate();
    		
    		
    		}catch(Exception e) {
    	    	
    	    	e.printStackTrace();
    	    	
    	    }
    		finally {
		        try {
					DataBaseConnect.CloseConnection(con, stmt);
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		    }

    		return 0;
    	}

    	
    	public ResultSet viewBook(String bookISBN)
    	{
    		Connection con = null;
    		PreparedStatement stmt = null;
    		
    		 try {
    			 
				con = DataBaseConnect.getconnect();
				stmt = con.prepareStatement("select * from Books where isbn=?");
				
				
				stmt.setString(1,bookISBN);
				
				ResultSet result = stmt.executeQuery();
				
				return result;
				
				
			 } catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			 }
    		
			return null;
    		
    	}

    	
    	public ResultSet viewAllBook()
    	{
    		Connection con = null;
    		PreparedStatement stmt = null;
    		 try {
    			 
				con = DataBaseConnect.getconnect();
				stmt = con.prepareStatement("select * from Books");
				
				
				ResultSet result = stmt.executeQuery();
				
				return result;
				
				
			 } catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			 }
			return null;
    		
    	}
    	
    	
    	public int updateBook(int id,String column,Object value){
    	
    		Connection con = null;
    		PreparedStatement stmt =null;
			try {
				con = DataBaseConnect.getconnect();
				stmt = con.prepareStatement("update Books set "+column+"=? where book_id=?");
				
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
}



