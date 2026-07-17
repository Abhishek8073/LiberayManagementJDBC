package Service;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Date;

import DatabaseOperations.BookDataBaseOperation;
import DatabaseOperations.RecordDataBaseOperation;
import Entities.Book;
import Entities.Records;
import Entities.Records.Role;
import Entities.Records.Status;

public class RecordService {
	
	private final RecordDataBaseOperation recordDAO = new RecordDataBaseOperation();
	
	
	public void borrowBook(int user_id,String isbn){
		
		 if (recordDAO.updateBorrowBookstatus(user_id,isbn)> 0) 
		 {
	           System.out.println("Book borrowed successfully.");
	     } 
		 else 
		 {
	           System.out.println("sorry can't borrow the book");
	     }
		
	}
	
	public void returnBook(int user_id,String isbn){
		
		 if (recordDAO.updateReturnBookstatus(user_id,isbn)> 0) 
		 {
	           System.out.println("Book return successfully");
	     } 
		 else 
		 {
	           System.out.println("Invalid Book");
	     }
		
	}

	
	public void viewRecord() {

	    ResultSet result = recordDAO.returnRecords();

	    try {

	        if (!result.next()) {
	            System.out.println("No records found.");
	            return;
	        }

	        do {

	            Records record = new Records();

	            record.setRecord_id(result.getInt("record_id"));
	            record.setBookTitle(result.getString("title"));
	            record.setBookAuthor(result.getString("author"));
	            record.setBookISBN(result.getString("isbn"));

	            record.setName(result.getString("name"));
	            record.setEmail(result.getString("email"));
	            record.setPhone(result.getString("phone"));

	            record.setRole(Role.valueOf(result.getString("role").toUpperCase()));

	            record.setBookstatus(
	                    Status.valueOf(result.getString("status").toUpperCase()));

	            record.setBoorowDate(
	                    result.getTimestamp("borrow_date").toLocalDateTime());

	            record.setDueDate(
	                    result.getTimestamp("due_date").toLocalDateTime());

	            Timestamp ts = result.getTimestamp("return_date");

	            if(ts != null){
	                record.setReturnDate(ts.toLocalDateTime());
	            }

	            System.out.println(record);
	            System.out.println("--------------------------------");

	        } while(result.next());

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}
	
		
		
	}


