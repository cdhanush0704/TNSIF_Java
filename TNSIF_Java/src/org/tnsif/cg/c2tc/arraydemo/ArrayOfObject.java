package org.tnsif.cg.c2tc.arraydemo;

class Book{
	String title;
	String author;
	double price;
	
	public Book(String title, String author, double price) {
		super();
		this.title = title;
		this.author = author;
		this.price = price;
	}
	
	void display() {
		System.out.println("Title : "+title);
		System.out.println("Author : "+author);
		System.out.println("Price : "+price);
	}
	
	
}

public class ArrayOfObject {

	public static void main(String[] args) {
		
		Book[] books = new Book[3];
		books[0] = new Book("Java", "Gosling", 999);
		books[1] = new Book("SpringBoot", "Mr. Lee", 849);
		books[2] = new Book("Web Technologies", "Chang Ming", 799);
		
		for (Book book : books) {
			System.out.println("---------------------");
			book.display();
			
		}
		System.out.println("---------------------");
		

	}

}
