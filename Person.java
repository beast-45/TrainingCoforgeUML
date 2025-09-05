package oopsdemo1;
import java.util.Scanner;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 3, 2025
 * Time    :2:15:00 PM
 * Project :CoreJava
 * Program to demonstrate working of constructors
 */

public class Person {
	private String name,constituency;
	private int age;
	private Scanner s;
	public Person() {
		super();
		System.out.println("voter Eligibility App : ");
		age = 0;
		name = "";
		constituency = "bengaluru";
		s = new Scanner(System.in);
	}
	public Person(String name,int age) {
		super();
		this.name = name;
		this.age = age;
		this.constituency = "Mumbai";
	}
	public Person(String name, String constituency, int age) {
		super();
		this.name = name;
		this.constituency = constituency;
		this.age = age;
	}
	void input(){
		System.out.println("Enter ur Name:");
		name=s.nextLine();
		System.out.println("Enter ur Age:");
		age=s.nextInt();
	}

	void print(){
		System.out.println("Name is :"+name);
		System.out.println("Age is :"+age);
		System.out.println("Constituency is :"+constituency);
	}

}
