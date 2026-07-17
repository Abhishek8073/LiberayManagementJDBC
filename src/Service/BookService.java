package Service;

import java.sql.ResultSet;
import java.sql.SQLException;

import DatabaseOperations.BookDataBaseOperation;
import Entities.Book;
import Entities.Book.Status;


public class BookService {

    private final BookDataBaseOperation bookDAO = new BookDataBaseOperation();
   
    public void addBookOperation(Book book) {

    	
        if (bookDAO.addData(book)> 0) {
            System.out.println("Book added successfully.");
        } else {
            System.out.println("Failed to add book.");
        }
    }

	
	public void udateBookOperation(int bookId,String column,Object value)
	{
	   
		 if (bookDAO.updateBook(bookId,column,value)> 0) 
		 {
	           System.out.println("Book updated successfully.");
	     } 
		 else 
		 {
	           System.out.println("Failed to update.");
	     }
		
		
	}
	
	
	public void viewBookOperation(String bookISBN){
		
		
		ResultSet result = bookDAO.viewBook(bookISBN);
		Book book = new Book();
		try {
			if(result.next())
			{
				book.setBookId(result.getInt("book_id"));
				book.setTitle(result.getString("title"));
                book.setAuthor(result.getString("author"));
                book.setStatus(Status.valueOf(result.getString("status").toUpperCase()));
                book.setIsbn(result.getString("isbn"));
				book.setTotalCopies(result.getInt("total_copies"));
			    book.setAvailableCopies(result.getInt("available_copies"));
			
			    System.out.println(book);
			}
			else
			{
				System.out.println("Book not available");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void viewAllBooksOperation()
	{
		ResultSet result = bookDAO.viewAllBook();
		Book book = new Book();
			try {
				if(!result.next()) {
					System.out.println("Books are not available");
				}
				while(result.next())
				{

		            book.setBookId(result.getInt("book_id"));
		            book.setTitle(result.getString("title"));
		            book.setAuthor(result.getString("author"));
		            book.setIsbn(result.getString("isbn"));
		            book.setStatus(Book.Status.valueOf(result.getString("status").toUpperCase()));
		            book.setTotalCopies(result.getInt("total_copies"));
		            book.setAvailableCopies(result.getInt("available_copies"));

		            System.out.println(book);
		            System.out.println("-------------------------------------");
					
				}
			} catch (SQLException e) {
			
				e.printStackTrace();
			}
		
		
		
	}
	
	void deleteBookOperation(){
		
	}


	

}
