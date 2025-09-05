package oopsdemo1;

import java.util.Scanner;

/**
* Author  :Manish.6.Verma
* Date    :Sep 3, 2025
* Time    :10:09:26 AM
* Project :CoreJava
*/

public class BookTest {
	public static void main(String[] args) {
		//new book object
		Book b1 = new Book();
		b1.setBookId(101);
		b1.setBookName("Harry Potter : The Order Of the Phoenix");
		b1.setPrice(5000);
		b1.setPublisher("J.K Rowling");
		
		//invoke getter methods
		System.out.println("----------------BOOK DETAILS-----------------");
		b1.display();
		System.out.println("BookID :" + b1.getBookId() + "\nTitle : " + b1.getBookName() + "\nPrice : " + b1.getPrice() + "\nPublisher : " + b1.getPublisher());
		System.out.println("The discount on the book is : " + b1.discount());
		System.out.println(b1);
		System.out.println("---------------------------------------------");
		
		//new book object 
		Book b2 = new Book();
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter book ID , name , price and publisher : ");
        b2.setBookId(scanner.nextInt());
        scanner.nextLine();
        b2.setBookName(scanner.nextLine());
        b2.setPrice(scanner.nextFloat());
        scanner.nextLine();
        b2.setPublisher(scanner.nextLine());
        scanner.close();
        
        System.out.println("-----------------BOOK DETAILS---------------------");
		b2.display();
		System.out.println("BookID :" + b2.getBookId() + "\nTitle : " + b2.getBookName() + "\nPrice : " + b2.getPrice() + "\nPublisher : " + b2.getPublisher());
		System.out.println(b2);
		System.out.println("---------------------------------------------");
	}

}
