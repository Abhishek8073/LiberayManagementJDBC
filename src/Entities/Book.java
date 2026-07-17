package Entities;

public class Book {

    private int bookId;
   
	private String title;
    private String author;
    private String isbn;
    private Status status;

    private int totalCopies;
    private int availableCopies;

    public enum Status {
        AVAILABLE,
        BORROWED
    }

   
    public Book() {
    }

    public Book(String title, String author, String isbn, Status status, int totalCopies, int availableCopies) {

        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.status = status;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }
    
    
    public String toString() {
        return "Book ID           : " + bookId +
               "\nTitle             : " + title +
               "\nAuthor            : " + author +
               "\nISBN              : " + isbn +
               "\nStatus            : " + status +
               "\nTotal Copies      : " + totalCopies +
               "\nAvailable Copies  : " + availableCopies;
    }

    // getters and setters
    public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}
	

	public int getTotalCopies() {
		return totalCopies;
	}

	public void setTotalCopies(int totalCopies) {
		this.totalCopies = totalCopies;
	}

	public int getAvailableCopies() {
		return availableCopies;
	}

	public void setAvailableCopies(int availableCopies) {
		this.availableCopies = availableCopies;
	}


}