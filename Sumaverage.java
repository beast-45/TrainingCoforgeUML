package controlflow;

import java.util.Scanner;

/**
 * Author  :Manish.6.Verma
 * Date    :Aug 30, 2025
 * Time    :9:33:54 AM
 * Project :CoreJava
 * This Program calculates the sum and average of set of numbers using scanner input.
 */
public class Sumaverage {
	public static void main(String[] args) {
		//Variable declarations
		int num1 , num2 , num3 , sum = 0;
		float average = 0;

		//Take input
		Scanner scanner =  new Scanner(System.in);

		System.out.println("Enter your Organisation : ");
		String org = scanner.nextLine();

		System.out.println("Enter 3 Numbers : ");
		num1 = scanner.nextInt();
		num2 = scanner.nextInt();
		num3 = scanner.nextInt();

		scanner.nextLine();
		System.out.println("Enter Your Name : ");
		String name = scanner.nextLine();

		//process
		boolean allOK = false;
		if(num1>100 && num2> 100 && num3>100) {
			sum = num1+num2+num3;
			average = sum/3;
			allOK = true;
		}else {
			System.out.println("Please Enter numbers greater than 100");
		}

		//Display Output
		if(allOK) {
			System.out.println("-------------------------------------------------");
			System.out.println("The sum of 3 numbers is : " + sum);
			System.out.println("The Average of 3 numbers is : " + average);
			System.out.println("Coded by : " + name + " at " + org);
			System.out.println("-------------------------------------------------");
		}
		scanner.close();
	}
}
