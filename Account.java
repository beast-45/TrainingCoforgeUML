package oopsdemo2;

/**
* Author  :Manish.6.Verma
* Date    :Sep 4, 2025
* Time    :9:48:18 AM
* Project :CoreJava
*/

public class Account {
	int accNo;
	String name;
	//Constructor
	public Account(int accNo, String name) {
		super();
		this.accNo = accNo;
		this.name = name;
	}
	void display()
	{
		System.out.println("************ Account Details ************");
		System.out.println("Account Number :"+accNo);
		System.out.println("Customer Name :"+name);
	}
}
