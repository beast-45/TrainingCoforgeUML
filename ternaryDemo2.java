package controlflow;
import java.util.Scanner;

/**
* Author  :Manish.6.Verma
* Date    :Sep 1, 2025
* Time    :11:52:05 AM
* Project :CoreJava
* Program to Check whether entered alphabet using Ternary Operator
*/

public class ternaryDemo2 {
	public static void main(String[] args) {
		  char myChar;
	        Scanner scanner=new Scanner(System.in);

	        System.out.println("Enter a Character :");
	        myChar=scanner.next().charAt(0); // Take Single character Input

	        // Ternary Operator
	        String output = (myChar >= 'a' && myChar <= 'z') || (myChar >= 'A' && myChar <= 'Z') ?
	        		myChar+" is an ALphabet" : myChar+" is Not an Alphabet";
	        System.out.println(output);
	}  
}
