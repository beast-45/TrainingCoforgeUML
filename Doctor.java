package oopsdemo2;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 4, 2025
 * Time    :10:35:42 AM
 * Project :CoreJava
 * Java program to implement Hierarchical Inheritance
 */

public class Doctor {
	int idNumber;
	String name;
	String address;
	//Constructor
	public Doctor(int id, String name, String address) {
		super();
		this.idNumber = id;
		this.name = name;
		this.address = address;
	}
	void display() {
		System.out.println("********* Doctor Details ***********");
		System.out.println("The name is :" + name);
		System.out.println("The number is :" + idNumber);
		System.out.println("The address is :" + address);
	}
}

class Specialist extends Doctor{
	String speciality;
	//Constructor
	public Specialist(int id, String name, String address, String speciality) {
		super(id, name, address);
		this.speciality = speciality;
	}
	//Method
	void display() {
		super.display(); // call base class method
		System.out.println("The speciality is :" + speciality);
	}
}

class NonSpecialist extends Doctor{
	//Constructor
	public NonSpecialist(int id, String name, String address) {
		super(id, name, address);
	}
	
}
