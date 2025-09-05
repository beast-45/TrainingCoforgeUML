package controlflow;
import java.util.Scanner;
/**
* Author  :Manish.6.Verma
* Date    :Sep 1, 2025
* Time    :9:37:07 AM
* Project :CoreJava
*/
//Program to find greatest of 2 numbers 
public class greatest2 {
	public static void main(String[] args) {
		int a,b;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter 2 Numbers : ");
		a = scanner.nextInt();
		b = scanner.nextInt();
		if(a>b) {
			System.out.println(a+" is the greater number");
		}else {
			System.out.println(b+" is the greater number");
		}
		scanner.close();
	}

}
