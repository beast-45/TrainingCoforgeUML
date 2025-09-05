package arraysdemo;
import java.util.Scanner;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 2, 2025
 * Time    :10:01:44 AM
 * Project :CoreJava
 * program to enter the elements in the array
 */

public class arraysInputOutput {
	public static void main(String[] args) {
		int[] marks = {78,56,23,44,90,98,67,55,35,84};  //array declaration and initialization
		System.out.println("---------------Array of marks-------------------");
		for(int i=0 ; i<marks.length ; i++) {
			System.out.print(marks[i]+" ");
		}
		System.out.println();
		System.out.println("The size of array is : "+marks.length);
		System.out.println("The first element of array is : "+marks[0]);
		System.out.println("The last element of the array is : "+marks[marks.length-1]);
		System.out.println("-------------------------------------------------");
		Scanner scanner = new Scanner(System.in);

		//enter values of array 2 at runtime :
		System.out.println("Enter Total Number of students : ");
		int n = scanner.nextInt();
		int[] marks2 = new int[n];
		System.out.println("Enter the "+n+" marks of marks2 array : ");
		for(int i=0 ; i<n ; i++) {
			marks2[i] = scanner.nextInt();
		}
		System.out.println("-----------------Marks 2 array ---------------");
		for(int i=0 ; i<n ; i++) {
			System.out.print(marks2[i]+" ");
		}
		scanner.close();

	}

}
