package DatabaseOperations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import DatabaseConnect.DataBaseConnect;

public class RecordDataBaseOperation {

	public int updateBorrowBookstatus(int userId, String isbn) {

	    Connection con = null;
	    PreparedStatement userStmt = null;
	    PreparedStatement bookStmt = null;
	    PreparedStatement checkStmt = null;
	    PreparedStatement insertStmt = null;
	    PreparedStatement statusStmt = null;
	    try {

	        con = DataBaseConnect.getconnect();
	        con.setAutoCommit(false);

	        // Check User
	        userStmt = con.prepareStatement(
	                "SELECT user_id FROM Users WHERE user_id=?");
	        userStmt.setInt(1, userId);

	        ResultSet userRs = userStmt.executeQuery();

	        if (!userRs.next()) {
	            System.out.println("User not found.");
	            return 0;
	        }

	        // Check Book
	        bookStmt = con.prepareStatement(
	                "SELECT book_id, available_copies FROM Books WHERE isbn=?");
	        bookStmt.setString(1, isbn);

	        ResultSet bookRs = bookStmt.executeQuery();

	        if (!bookRs.next()) {
	            System.out.println("Book not found.");
	            return 0;
	        }

	        int bookId = bookRs.getInt("book_id");
	        int availableCopies = bookRs.getInt("available_copies");

	        if (availableCopies <= 0) {
	            System.out.println("Book is not available.");
	            return 0;
	        }

	        // Check if already borrowed
	        checkStmt = con.prepareStatement(
	                "SELECT record_id FROM Records " +
	                "WHERE user_id=? AND book_id=? AND status='borrowed'");

	        checkStmt.setInt(1, userId);
	        checkStmt.setInt(2, bookId);

	        ResultSet checkRs = checkStmt.executeQuery();

	        if (checkRs.next()) {
	            System.out.println("User has already borrowed this book.");
	            return 0;
	        }

	        // Insert Record
	        insertStmt = con.prepareStatement(
	                "INSERT INTO Records(book_id,user_id,borrow_date,due_date,status) " +
	                "VALUES(?,?,NOW(),DATE_ADD(NOW(),INTERVAL 15 DAY),'borrowed')");

	        insertStmt.setInt(1, bookId);
	        insertStmt.setInt(2, userId);

	        insertStmt.executeUpdate();

	        // Update Available Copies
	        PreparedStatement updateBook = con.prepareStatement(
	                "UPDATE Books " +
	                "SET available_copies = available_copies - 1 " +
	                "WHERE book_id=?");

	        updateBook.setInt(1, bookId);

	        updateBook.executeUpdate();

	        // If no copies left, update status
	        statusStmt = con.prepareStatement(
	                "UPDATE Books " +
	                "SET status='borrowed' " +
	                "WHERE book_id=? AND available_copies=0");

	        statusStmt.setInt(1, bookId);

	        statusStmt.executeUpdate();

	        con.commit();

	        return 1;

	    } catch (Exception e) {

	        try {
	            if (con != null)
	                con.rollback();
	        } catch (SQLException ex) {
	            ex.printStackTrace();
	        }

	        e.printStackTrace();
	    } finally {

	        try {
	            if (con != null) {
	                con.setAutoCommit(true);
	                con.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    return 0;
	}
	
	
	
	public int updateReturnBookstatus(int userId, String isbn) {

	    Connection con = null;
	    PreparedStatement bookStmt = null;
	    PreparedStatement checkStmt = null;
	    PreparedStatement updateRecord = null;
	    PreparedStatement statusStmt = null;
	    try {

	        con = DataBaseConnect.getconnect();
	        con.setAutoCommit(false);

	        // Get book_id from ISBN
	        bookStmt = con.prepareStatement(
	                "SELECT book_id FROM Books WHERE isbn=?");

	        bookStmt.setString(1, isbn);

	        ResultSet bookRs = bookStmt.executeQuery();

	        if (!bookRs.next()) {
	            System.out.println("Book not found.");
	            return 0;
	        }

	        int bookId = bookRs.getInt("book_id");

	        // Check whether the user has borrowed this book
	        checkStmt = con.prepareStatement(
	                "SELECT record_id FROM Records " +
	                "WHERE book_id=? AND user_id=? AND status='borrowed'");

	        checkStmt.setInt(1, bookId);
	        checkStmt.setInt(2, userId);

	        ResultSet checkRs = checkStmt.executeQuery();

	        if (!checkRs.next()) {
	            System.out.println("This user has not borrowed this book.");
	            return 0;
	        }

	        int recordId = checkRs.getInt("record_id");

	        // Update the record
	        updateRecord = con.prepareStatement(
	                "UPDATE Records " +
	                "SET return_date = NOW(), status='returned' " +
	                "WHERE record_id=?");

	        updateRecord.setInt(1, recordId);

	        int rows1 = updateRecord.executeUpdate();

	        // Increase available copies
	        PreparedStatement updateBook = con.prepareStatement(
	                "UPDATE Books " +
	                "SET available_copies = available_copies + 1 " +
	                "WHERE book_id=?");

	        updateBook.setInt(1, bookId);

	        int rows2 = updateBook.executeUpdate();

	        // Change status to AVAILABLE
	        statusStmt = con.prepareStatement(
	                "UPDATE Books " +
	                "SET status='available' " +
	                "WHERE book_id=?");

	        statusStmt.setInt(1, bookId);

	        statusStmt.executeUpdate();

	        con.commit();

	        return (rows1 > 0 && rows2 > 0) ? 1 : 0;

	    } catch (Exception e) {

	        try {
	            if (con != null)
	                con.rollback();
	        } catch (SQLException ex) {
	            ex.printStackTrace();
	        }

	        e.printStackTrace();

	    } finally {

	        try {
	            if (con != null) {
	                con.setAutoCommit(true);
	                con.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    return 0;
	}
	
	
	
	
	public ResultSet returnRecords()
	{
		Connection con = null;
	    PreparedStatement stmt = null;
	    
	    try {
	    	con = DataBaseConnect.getconnect();
			stmt = con.prepareStatement("SELECT\r\n"
					+ "    r.record_id,\r\n"
					+ "    r.borrow_date,\r\n"
					+ "    r.due_date,\r\n"
					+ "    r.return_date,\r\n"
					+ "    r.status,\r\n"
					+ "\r\n"
					+ "    b.title,\r\n"
					+ "    b.author,\r\n"
					+ "    b.isbn,\r\n"
					+ "\r\n"
					+ "    u.name,\r\n"
					+ "    u.email,\r\n"
					+ "    u.phone,\r\n"
					+ "    u.role\r\n"
					+ "\r\n"
					+ "FROM Records r\r\n"
					+ "JOIN Books b ON r.book_id = b.book_id\r\n"
					+ "JOIN Users u ON r.user_id = u.user_id;");
			
			ResultSet result = stmt.executeQuery();
			
			return result;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		};
	    
		return null;
	}
	
	
}
