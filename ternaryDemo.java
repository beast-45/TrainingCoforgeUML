package controlflow;
import java.util.Scanner;
/**
* Author  :Manish.6.Verma
* Date    :Sep 1, 2025
* Time    :11:45:59 AM
* Project :CoreJava
* 
* Ternary Operator : It is a conditional Operator used in place of If-Else for Simple condition.
 * It Takes 3 Operands
 * Syntax: variable = condition ? expr1 : expr2
 *
 * Program to find Max of 2 Numbers
*/

public class ternaryDemo {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int a , b , max;
		System.out.println("Enter 2 Numbers : ");
		a = scanner.nextInt();
		b = scanner.nextInt();
		System.out.println("First number : "+a);
		System.out.println("Second number : "+a);
		
		String msg = (a > b) ? "A is Greatest" : "B is greatest";
		System.out.println(msg);
		
		max = (a>b) ? a : b;
		System.out.println("The max is : "+max);
		scanner.close();
		
	}

}
