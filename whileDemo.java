package controlflow;

/**
* Author  :Manish.6.Verma
* Date    :Sep 1, 2025
* Time    :12:26:43 PM
* Project :CoreJava
* 
* Program to display ur name 10 times & nos from 1-10
*/

public class whileDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i=1;
		while(i<=10) {
			System.out.println(i+".James");
			i+=1;
		}
		System.out.println("Loop Exited.");
		System.out.println("Reversing the Loop :");
		while(i>0) {
			System.out.print(i+".James");
			i-=1;
		}
		System.out.println("Reverse Loop Exited.");
	}

}
