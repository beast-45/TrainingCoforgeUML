package oopsdemo3;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 4, 2025
 * Time    :2:36:07 PM
 * Project :CoreJava
 * Program to demonstrate Method Overloading. - Static Polymorphism
 *
 * Overload add() method with different type/no. of Arguments
 */

class Addition{
	public void add() {
		System.out.println("Method Overloading Demo");
	}
	public void add(int a , int b) {
		System.out.println("The addition of 2 integers is : "+(a+b));
	}
	public void add(double a , double b) {
		System.out.println("The addition of 2 floats is : "+(a+b));
	}
	public void add(int a , int b , int c) {
		System.out.println("The addition of 3 integers is : "+(a+b+c));
	}
	public void add(String s1 , String s2) {
		System.out.println("The addition of 2 Strings is : "+(s1+s2));
	}
}

public class OverloadDemo {
	public static void main(String[] args) {
		Addition ad = new Addition();
		ad.add();
		ad.add(5,6);
		ad.add(5.7,6.7);
		ad.add(5,6,7);
		ad.add("New ","York");
	}
}
