package controlflow;

import java.util.Scanner;

/**
* Author  :Manish.6.Verma
* Date    :Sep 1, 2025
* Time    :3:09:13 PM
* Project :CoreJava
* Program to Print the table of a number
*/

public class multiplication {
	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		int n;
		System.out.println("Enter a number : ");
		n = scanner.nextInt();
		for(int i=1 ; i<=10 ; i++) {
			int m = n * i;
			System.out.println(n + " * " + i + " = " + m );
		}
		scanner.close();
	}

}
