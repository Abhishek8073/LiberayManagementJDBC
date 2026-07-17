package Update;

import java.util.Scanner;

import Entities.Users;
import Entities.Users.Role;
import Service.UserService;
import ShowMessages.ShowMessages;


public class UpdateUser {
	
	public void updateUser(int userId)
	{
		
		Scanner sc = new Scanner(System.in);
		Role role = null;
		
		boolean exit = true;
		
		while(exit)
		{
			Users user = new Users();
			user.setUser_id(userId);
			
			UserService service = new UserService();
			System.out.println("choose the following");
			ShowMessages sm = new ShowMessages();
			sm.ShowUserUpdateMessages();
			
			System.out.println("Enter your choice");
			int choice = sc.nextInt();
			sc.nextLine();
			
			switch(choice)
			{
				case 1:
					
					System.out.println("Enter the User name");
					String name = sc.nextLine();
//					book.setTitle(title);
					service.udateUserOperation(user.getUser_id(),"name",name);
					break;
					
				case 2:
					
					System.out.println("Enter the User email");
					String email = sc.nextLine();
//					book.setAuthor(author);
					service.udateUserOperation(user.getUser_id(),"author",email);
					break;
					
				case 3:
					
					System.out.println("Enter the User phone");
					String phone = sc.next();
//					book.setIsbn(isbn);
					service.udateUserOperation(user.getUser_id(),"isbn",phone);
					break;
					
				case 4:
					
					while(role == null)
					{
						System.out.println("Enter the User Role");
						try {
						role = Role.valueOf(sc.next().toUpperCase());
//						book.setStatus(status);

						  service.udateUserOperation(user.getUser_id(),"role",role.toString().toLowerCase());
					       
					    } catch (IllegalArgumentException e) {
					        System.out.println("Invalid Role! Please enter ADMIN/MEMBER.");
					    }
					}
				
					break;
					
				case 5: 
					System.out.println("Back to the main menu");
                    exit = false;
					break;
					
				default : System.out.println("Invalid Choice");
					break;
			}
		}
		
	}

}
