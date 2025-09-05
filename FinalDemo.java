package oopsdemo3;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 5, 2025
 * Time    :11:55:04 AM
 * Project :CoreJava
 */

/*
Final Variable - Variable’s content cannot be modified
Final Method - A final method cannot be overridden. 
Final Class - Cannot extend a Final class
 */
//FINAL METHOD CAN'T BE OVERRIDDEN
final class Hello{
	final void display() {
		System.out.println("this is a final method");
	}
}
//
//class World extends Hello{       // FINAL CLASSES CAN'T BE EXTENDED
//	final void display(){
//		System.out.println("This is a final method");
//	}
//}

public class FinalDemo {

	public static void main(String[] args) {
		
		final int AGE = 20;
		final float PI = 3.142f;
		
//		AGE = 30;   FINAL VARIABLES CAN'T BE MODIFIED


	}

}
