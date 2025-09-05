package oopsdemo2;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 4, 2025
 * Time    :12:09:10 PM
 * Project :CoreJava
 * In Java, aggregation represents HAS-A relationship, 
 * which means when a class contains reference of another class known to have aggregation.
 * 
 * When you want to use some property or behaviour of any class without the requirement of modifying it 
 * or adding more functionality to it, in such case Aggregation 
 */

public class Book {
	private String name;
	private int price;

	private Publisher publisher;
	private Author author;

	public Book(String name, int price, Publisher publisher, Author author) {
		super();
		this.name = name;
		this.price = price;
		this.publisher = publisher;
		this.author = author;
	}
	void display()
	{
		System.out.println("*************** Book Details ****************");
		System.out.println("Book Name    : "+name);
		System.out.println("Book Price   : "+price);

		System.out.println("------------Author Details----------");
		System.out.println("Author Name  : "+author.authorName);
		System.out.println("Author Age   : "+author.age);
		System.out.println("Author place : "+author.place);

		System.out.println("------------Publisher Details-------");
		System.out.println("Publisher Name: "+publisher.name);
		System.out.println("Publisher ID  : "+publisher.publisherID);
		System.out.println("Publisher City: "+publisher.city);

	}

}
