package oopsdemo1;

import java.util.Scanner;

/**
* Author  :Manish.6.Verma
* Date    :Sep 3, 2025
* Time    :12:31:00 PM
* Project :CoreJava
*/

public class ComplexTest {

	public static void main(String[] args) {
		Complex c1 = new Complex(10.3,67.4);
		Complex c2 = new Complex(8.7,3.6);
		Complex c3 = new Complex(1.0,1.0);
		c1.add(c2);
		System.out.println("Addition od 2 complex numbers is : ");
		c1.display();
		c2.add(c3);
		c2.display();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the real and imaginary parts of the number : ");
		double r = sc.nextDouble();
		double i = sc.nextDouble();
		
		Complex c4 = new Complex(r,i);
		c2.add(c4);
		c2.display();
		
	}

}
