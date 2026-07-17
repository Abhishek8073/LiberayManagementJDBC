package Entities;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Users {

    private int user_id;
    private String name;
    private String email;
    private Role role;
    private String phone;
    private LocalDateTime createdAt;

    public enum Role {
        ADMIN,
        MEMBER
    }

    public Users(){}
    public Users(String name, String email, Role role, String phone)
    {
    	
    	this.name = name;
    	this.email = email;
    	this.role = role;
    	this.phone = phone;
    	
    }
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime localDateTime) {
		this.createdAt = localDateTime;
	}
	
	 public String toString() {
	        return "UserId              : " + user_id +
	               "\nUserName          : " + name +
	               "\nEmail             : " + email +
	               "\nPhone             : " + phone +
	               "\nRole              : " + role +
	               "\nCreated Date      : " + createdAt;
	              
	    }
    
    
}