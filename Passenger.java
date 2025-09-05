package oopsdemo2;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 3, 2025
 * Time    :4:40:05 PM
 * Project :CoreJava
 */

public class Passenger {
	private String name;
	private int age;
	private String passportNumber;
	
	//generate constructor
	public Passenger(String name, int age, String passportNumber) {
		super();
		this.name = name;
		this.age = age;
		this.passportNumber = passportNumber;
	}
	
     public void displayPassengerDetails() {
      System.out.println("----- Passenger Details -----");
      System.out.println("Name: " + name);
      System.out.println("Age: " + age);
      System.out.println("Passport Number: " + passportNumber);
  }
	
}
