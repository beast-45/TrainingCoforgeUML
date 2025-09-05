package controlflow;
import java.util.Scanner;
/**
* Author  :Manish.6.Verma
* Date    :Sep 1, 2025
* Time    :10:04:45 AM
* Project :CoreJava
*/
//Program to check if the number is odd or even
public class oddEven {
	public static void main(String[] args) {
		//variable declaration
		int num;
		
		//scanner
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a number : ");
		num = scanner.nextInt();
		
		//if else block
		if(num%2 == 0) {
			System.out.println(num+" is an even number");
		}else {
			System.out.println(num+" is an odd number");
		}
		scanner.close();
	}

}
