
public class Book extends SetDemo {
 
	int book_id;
	String title, author, publisher;
	int quantity;
	
	public Book(int book_id, String title, String author, String publisher, int quantity) {
		 this.book_id = book_id;
		 this.title = title;
		 this.author = author;
		 this.publisher= publisher;
		 this.quantity = quantity;	 
	}
	
	public String toString() {
		return book_id + "-->"+ title + "-->" + author + "-->" + publisher + "-->" + quantity;
	}
	
	public boolean equals(Object o) {
		return (this.book_id ==((Book)o).book_id);	
	}
	
	public int hashcode() {
		return book_id;	
	}
	
}
