package basics;

import java.util.Scanner;

/**
 * Author  :Manish.6.Verma
 * Date    :Aug 30, 2025
 * Time    :9:33:54 AM
 * Project :CoreJava
 * This Program calculates the sum and average of set of numbers using scanner input.
 */
public class SumAverage {
	public static void main(String[] args) {
		//Variable declarations
		int num1 , num2 , num3 , sum;
		float average;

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
		sum = num1+num2+num3;
		average = sum/3;

		//Display Output
		System.out.println("-------------------------------------------------");
		System.out.println("The sum of 3 numbers is : " + sum);
		System.out.println("The Average of 3 numbers is : " + average);
		System.out.println("Coded by : " + name + " at " + org);
		System.out.println("-------------------------------------------------");
		scanner.close();
	}
}
