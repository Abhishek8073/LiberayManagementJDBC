package Service;

import java.sql.ResultSet;
import java.sql.SQLException;

import DatabaseConnect.DataBaseConnect;
import DatabaseOperations.UserDataBaseOperation;
import Entities.Book;
import Entities.Users;
import Entities.Users.Role;
import Entities.Book.Status;

public class UserService {

    private final UserDataBaseOperation userDAO = new UserDataBaseOperation();
   
    public void addUserOperation(Users user) {

    	
        if (userDAO.addData(user)> 0) {
            System.out.println("User added successfully.");
        } else {
            System.out.println("Failed to add User.");
        }
    }



	
	public void udateUserOperation(int userId,String column,Object value)
	{
	   
		 if (userDAO.updateUser(userId,column,value)> 0) 
		 {
	           System.out.println("User updated successfully.");
	     } 
		 else 
		 {
	           System.out.println("Failed to update.");
	     }
		
		
	}
	
public void viewUserOperation(int userId){
		
		
		ResultSet result = userDAO.viewUser(userId);
		Users user = new Users();
		try {
			if(result.next())
			{
				user.setUser_id(result.getInt("user_id"));
				user.setName(result.getString("name"));
				user.setEmail(result.getString("email"));
				user.setPhone(result.getString("phone"));
				user.setRole(Role.valueOf(result.getString("role").toUpperCase()));
				user.setCreatedAt(result.getTimestamp("created_at").toLocalDateTime());
			
			    System.out.println(user);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void viewAllUserOperation()
	{
		ResultSet result = userDAO.viewAllUser();
		Users user = new Users();
			try {
				while(result.next())
				{

					user.setUser_id(result.getInt("user_id"));
					user.setName(result.getString("name"));
					user.setEmail(result.getString("email"));
					user.setPhone(result.getString("phone"));
					user.setRole(Role.valueOf(result.getString("role").toUpperCase()));
					user.setCreatedAt(result.getTimestamp("created_at").toLocalDateTime());

		            System.out.println(user);
		            System.out.println("-------------------------------------");
					
				}
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		
		
	}
//	
//	void deleteBookOperation(){
//		
//	}

}
