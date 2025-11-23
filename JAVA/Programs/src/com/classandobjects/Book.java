package com.classandobjects;

public class Book {
	int bookId;
	String Name;
	String Author;
	Double price;
	
	Book(int id, String Name, String Author, Double price){
		this.bookId=id;
		this.Name=Name;
		this.Author=Author;
		this.price=price;
	}
	Book(){
		
	}

	void setBookName(String nam) {
		this.Name=nam;
	}
	void setAuthor(String author) {
		this.Author=author;
	}
	void setPrice(double price) {
		this.price=price;
	}
	String getBookName() {
		return Name;
	}
	String getAuthor() {
		return Author;
	}
	double getPrice() {
		return price;
	}
	void display() {
		System.out.println("Book Name is : "+ Name);
		System.out.println("Book author is : "+Author);
		System.out.println("Book Price is : "+price);
	}
	
	public static void main (String[]args) {
		Book b1= new Book();
		b1.setBookName("Java");
		b1.setAuthor("P. Parker");
		b1.setPrice(250);
		b1.display();
		
		Book b2= new Book();
		b2.setBookName("DBMS");
		b2.setAuthor("T. Stark");
		b2.setPrice(300);
		b2.display();
		
		Book b3= new Book(102,"abc","Xyz",95.00);
		b3.display();
		
		System.out.println("By getter method :" +b1.getBookName());
	}
	

}
