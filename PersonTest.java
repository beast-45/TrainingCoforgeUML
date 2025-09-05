package oopsdemo1;

import java.util.Scanner;

/**
* Author  :Manish.6.Verma
* Date    :Sep 3, 2025
* Time    :2:22:21 PM
* Project :CoreJava
*/

public class PersonTest {
	public static void main(String[] args) {
		Person objPerson1 = new Person();
		objPerson1.input();
		objPerson1.print();
		
		System.out.println("---------------------------------");
		Person objPerson2 = new Person("Mike",45);
		objPerson2.print();
		
		System.out.println("---------------------------------");
		Person objPerson3 = new Person("Manish","Jammu",45);
		objPerson3.print();
		
		System.out.println("---------------------------------");
		Scanner s = new Scanner(System.in);
		System.out.println("Enter Name , constituency and age : ");
		String name = s.next();
		String cons = s.next();
		int a = s.nextInt();
		
		Person objPerson4 = new Person(name,cons,a);
		objPerson4.print();
	}

}
