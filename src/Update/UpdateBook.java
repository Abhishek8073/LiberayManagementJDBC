package Update;



import java.util.Scanner;

import Entities.Book;
import Entities.Book.Status;
import Service.BookService;
import ShowMessages.ShowMessages;

public class UpdateBook {

	

	public void updateBook(int bookId)
	{
		Scanner sc = new Scanner(System.in);
		Status status = null;
		boolean exit = true;
		while(exit)
		{
			Book book = new Book();
			book.setBookId(bookId);
			BookService service = new BookService();
			System.out.println("choose the following");
			ShowMessages sm = new ShowMessages();
			sm.ShowBookUpdateMessages();
			System.out.println("Enter your choice");
			int choice = sc.nextInt();
			sc.nextLine();
			
			switch(choice)
			{
				case 1:
					
					System.out.println("Enter the Book title");
					String title = sc.nextLine();
//					book.setTitle(title);
					service.udateBookOperation(book.getBookId(),"title",title);
					break;
					
				case 2:
					
					System.out.println("Enter the Book author");
					String author = sc.nextLine();
//					book.setAuthor(author);
					service.udateBookOperation(book.getBookId(),"author",author);
					break;
					
				case 3:
					
					System.out.println("Enter the Book ISBN");
					String isbn = sc.next();
//					book.setIsbn(isbn);
					service.udateBookOperation(book.getBookId(),"isbn",isbn);
					break;
					
				case 4:
					
					while(status == null)
					{
						System.out.println("Enter the Book status");
						try {
						status = Status.valueOf(sc.next().toUpperCase());
//						book.setStatus(status);

						  service.udateBookOperation(book.getBookId(),"status",status.toString().toLowerCase());
					       
					    } catch (IllegalArgumentException e) {
					        System.out.println("Invalid status! Please enter AVAILABLE or BORROWED.");
					    }
					}
				
					break;
					
				case 5:
					
					System.out.println("Enter the number of copies of book");
					int totalCopies = sc.nextInt();
//					book.setTotalCopies(totalCopies);
					service.udateBookOperation(book.getBookId(),"total_copies",totalCopies);
					break;
					
				case 6:
					
					System.out.println("Enter the number of available copies of book");
					int availableCopies = sc.nextInt();
//					book.setAvailableCopies(availableCopies);
					service.udateBookOperation(book.getBookId(),"available_copies",availableCopies);
					break;
					
				case 7: 
					System.out.println("Back to the main menu");
                    exit = false;
					break;
					
				default : System.out.println("Invalid Choice");
					break;
			}
		}
	}
}
