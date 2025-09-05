package oopsdemo2;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 4, 2025
 * Time    :10:46:55 AM
 * Project :CoreJava
 * //Hierarchical Inheritance Demo
 */

public class Customer {
	private String name;
	private String email;
	public Customer(String name, String email) {
		super();
		this.name = name;
		this.email = email;
	}
	public void display(){
		System.out.println("********** Customer Details ************");
		System.out.println("Customer Name    : "+name);
		System.out.println("Email            : "+email);
	}
}
