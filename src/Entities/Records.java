package Entities;

import java.time.LocalDateTime;

public class Records{
	
	private int book_id;
	private int record_id;
    private String bookTitle;
    private String bookAuthor;
    private String bookISBN;
    private Status bookstatus; 
    private int total_copies;
    private int available_copies;
    private int user_id;
    private String name;
    private String email;
    private Role role;
    private String phone;
    private LocalDateTime createdAt;
    private LocalDateTime boorowDate;
    private LocalDateTime dueDate;
    private LocalDateTime returnDate;
    
    public enum Status {
        RETURNED,
        BORROWED
    }
    
    public enum Role {
        ADMIN,
        MEMBER
    }
    
    
    public Records(){}
    
    
  
	public int getBook_id() {
		return book_id;
	}

	public void setBook_id(int book_id) {
		this.book_id = book_id;
	}

	public int getRecord_id() {
		return record_id;
	}

	public void setRecord_id(int record_id) {
		this.record_id = record_id;
	}

	public String getBookTitle() {
		return bookTitle;
	}

	public void setBookTitle(String bookTitle) {
		this.bookTitle = bookTitle;
	}

	public String getBookAuthor() {
		return bookAuthor;
	}

	public void setBookAuthor(String bookAuthor) {
		this.bookAuthor = bookAuthor;
	}

	public String getBookISBN() {
		return bookISBN;
	}

	public void setBookISBN(String bookISBN) {
		this.bookISBN = bookISBN;
	}

	public Status getBookstatus() {
		return bookstatus;
	}

	public void setBookstatus(Status bookstatus) {
		this.bookstatus = bookstatus;
	}

	public int getTotal_copies() {
		return total_copies;
	}

	public void setTotal_copies(int total_copies) {
		this.total_copies = total_copies;
	}

	public int getAvailable_copies() {
		return available_copies;
	}

	public void setAvailable_copies(int available_copies) {
		this.available_copies = available_copies;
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

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getBoorowDate() {
		return boorowDate;
	}

	public void setBoorowDate(LocalDateTime boorowDate) {
		this.boorowDate = boorowDate;
	}

	public LocalDateTime getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDateTime dueDate) {
		this.dueDate = dueDate;
	}

	public LocalDateTime getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(LocalDateTime returnDate) {
		this.returnDate = returnDate;
	}


	@Override
	public String toString() {
	    return "Record ID      : " + record_id +
	           "\nBook Title    : " + bookTitle +
	           "\nBook Author   : " + bookAuthor +
	           "\nBook ISBN     : " + bookISBN +
	           "\nBook Status   : " + bookstatus +
	           "\nUser Name     : " + name +
	           "\nUser Email    : " + email +
	           "\nUser Role     : " + role +
	           "\nUser Phone    : " + phone +
	           "\nCreated At    : " + createdAt +
	           "\nBorrow Date   : " + boorowDate +
	           "\nDue Date      : " + dueDate +
	           "\nReturn Date   : " + (returnDate == null ? "Not Returned" : returnDate);
	}
   
	
 
}