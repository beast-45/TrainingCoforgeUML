package controlflow;
import java.util.Scanner;
/**
* Author  :Manish.6.Verma
* Date    :Sep 1, 2025
* Time    :10:10:00 AM
* Project :CoreJava
*/
//program to check whether entered number is single digit or not
public class singledigit {

	public static void main(String[] args) {
		//variable declaration
		int num;
		
		//scanner input
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter a number : ");
		num = scanner.nextInt();
		
		//process
		if(num>-10 && num<10) {
			System.out.println(num+" is a singe digit number");
		}else {
			System.out.println(num+" is a not a single digit number");
		}
		scanner.close();
	}

}
