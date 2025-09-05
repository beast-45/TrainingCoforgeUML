package controlflow;
import java.util.Scanner;
/**
* Author  :Manish.6.Verma
* Date    :Sep 1, 2025
* Time    :3:00:36 PM
* Project :CoreJava
*/

public class factorial {

	public static void main(String[] args) {
		int n , fact = 1;
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number : ");
		n = scanner.nextInt();
		for(int i=n ; i>=1 ; i--) {
			fact *= i;
		}
		System.out.println("The factorial of "+n+" is : "+fact);
		scanner.close();
		
	}

}
