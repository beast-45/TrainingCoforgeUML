package oopsdemo1;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 3, 2025
 * Time    :12:23:14 PM
 * Project :CoreJava
 * Program to add 2 complex numbers- Real & Imaginary part
 */

public class Complex {
	private double real;
	private double imaginary;
	//Parameterized constructor
	public Complex(double real, double imaginary) {
		super();
		this.real = real;
		this.imaginary = imaginary;
	}
	//Method which accepts object as an argument
	public void add(Complex obj) {
		this.real += obj.real;
		this.imaginary = obj.imaginary;
	}
	public void display() {
		System.out.println("r"+this.real+" +i"+this.imaginary);
	}
}
