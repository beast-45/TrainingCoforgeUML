package oopsdemo1;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 2, 2025
 * Time    :4:25:19 PM
 * Project :CoreJava
 * Main Class to test the student class
 * Java program to implement object oriented programming
 */

public class studentTest {
	public static void main(String[] args) {
		Student s1 = new Student();
		Student s2 = new Student();
		
		s1.input();
		float tot = s1.calculate();
		s1.display();
		System.out.println("Total is Displayed from main: "+tot);
		
		//invoke methods of student class using dot operator
		
		s2.input();
		float tot2 = s1.calculate();
		s1.display();
		System.out.println("Total is Displayed from main: "+tot2);

	}

}
