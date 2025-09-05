package oopsdemo2;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 4, 2025
 * Time    :10:40:40 AM
 * Project :CoreJava
 * // Java program to implement Hierarchical Inheritance
 * 
 * 				Doctor
 *     Specialist	 NonSpecialist
 */

public class HierarchialDemo1 {
	public static void main(String[] args) {
		//invoke child class Specialist constructor
		Specialist spObj=new Specialist(1001,"Mary","New York","Cardiologist");
		Specialist spOb2=new Specialist(1001,"Eva","Seattle","Dermat");
		Specialist spOb3=new Specialist(1001,"Sam","Melbourne","Physician");

		spObj.display(); // invoke child class Specialist display() method
		System.out.println();
		spOb2.display(); // invoke child class Specialist display() method
		System.out.println();
		spOb3.display(); // invoke child class Specialist display() method
		System.out.println();

		//invoke child class NonSpecialist constructor

		NonSpecialist nspObj=new NonSpecialist(1005,"John","Sydney");
//		NonSpecialist nspOb2=new NonSpecialist(1005,"","Sydney");
		nspObj.display();// invoke base class Doctor display() method
	}

}
