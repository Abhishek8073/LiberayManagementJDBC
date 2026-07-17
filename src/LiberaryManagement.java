
import java.util.Scanner;

import Entities.Book;
import Entities.Book.Status;
import Entities.Users;
import Entities.Users.Role;
import Service.BookService;
import Service.RecordService;
import Service.UserService;
import ShowMessages.ShowMessages;
import Update.UpdateBook;
import Update.UpdateUser;

public class LiberaryManagement {
	
	
	
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		
		Book book = null;
		Users user = null;
		Record record = null;
		
		Status status = null;
		Role role = null;
		
		BookService service = new BookService();
		UserService uservice = new UserService();
		RecordService rservice = new RecordService();
	
		while(true)
		{
			
			ShowMessages sm = new ShowMessages();
			sm.ShowMainMessages();
			
			System.out.println("Enter your choice");
			int choice = sc.nextInt(); 
			sc.nextLine();
			
			
			
			switch(choice)
			{
				case 1:
					
					System.out.println("Enter the Book title");
					String title = sc.nextLine();
					System.out.println("Enter the Book author");
					String author = sc.nextLine();
					System.out.println("Enter the Book ISBN");
					String isbn = sc.next();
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
				
					System.out.println("Enter the total number of copies");
					int totalCopies = sc.nextInt();
					System.out.println("Enter the total number of avilable copies");
					int availableCopies = sc.nextInt();
					
					book = new Book(title,author,isbn,status,totalCopies,availableCopies);
				    service.addBookOperation(book);
				    
					break;
					
				case 2:
					
							System.out.println("enter the Book Id you want update");
							int bookId = sc.nextInt();
							UpdateBook ub = new UpdateBook();
							ub.updateBook(bookId);
							break;
					
				case 3:
					
					System.out.println("enter the Book ISBN you want view");
					isbn = sc.next();
					service.viewBookOperation(isbn);
					break;
					
				case 4:
				
					service.viewAllBooksOperation();
					break;
					
				case 5:
					
					System.out.println("Enter the User name");
					String name = sc.nextLine();
					
					System.out.println("Enter the User email");
					String email = sc.nextLine();

					while (role == null) {
					    System.out.print("Enter Role (ADMIN/MEMBER): ");
					    
					    try {
					        role = Role.valueOf(sc.nextLine().trim().toUpperCase());
					    } catch (IllegalArgumentException e) {
					        System.out.println("Invalid role! Enter ADMIN or MEMBER.");
					    }
					    
					}
					
					System.out.println("Enter the phone number");
					String phone = sc.nextLine();
					
					user = new Users(name,email,role,phone);
				    uservice.addUserOperation(user);
					break;
					
				case 6:
					
					System.out.println("enter the  userId you want update");
					int userId = sc.nextInt();
					UpdateUser uu = new UpdateUser();
					uu.updateUser(userId);
					
					break;
					
				case 7:
					System.out.println("enter the User Id you want view");
					userId = sc.nextInt();
					uservice.viewUserOperation(userId);
					break;
					
				case 8:
					uservice.viewAllUserOperation();
					break;
					
				case 9:
					System.out.println("enter your UserId");
					userId = sc.nextInt();
					System.out.println("enter the book isbn you want borrow");
					isbn = sc.next();
					
					rservice.borrowBook(userId,isbn);
					
					break;
					
				case 10:
					
					System.out.println("enter your UserId");
					userId = sc.nextInt();
					System.out.println("enter the book isbn you want return");
					isbn = sc.next();
					
					rservice.returnBook(userId,isbn);
					
					break;

				case 11:
					
					rservice.viewRecord();
					break;

				case 12:
					System.out.println("Thank you!");
					sc.close();
					return;
					
				default : System.out.println("Invalid chioce");	
					break;
			}
		}
			
	}

}
