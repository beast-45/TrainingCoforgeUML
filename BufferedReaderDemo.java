package basics;
/**
 * Author  :Manish.6.Verma
 * Date    :Aug 30, 2025
 * Time    :10:35:23 AM
 * Project :CoreJava
 */


import java.io.BufferedReader;
import java.io.InputStreamReader;

public class BufferedReaderDemo {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); 

		System.out.println("Enter Your Name : ");
		String name = br.readLine();

		System.out.println("Enter Your Age : ");
		int age = Integer.parseInt(br.readLine());
		System.out.println("Enter Your salary : ");
		int salary = Integer.parseInt(br.readLine());
		System.out.println("Welcome " + name + " ,your age is : " + age + " Years, Your Salary is : " + salary);
		br.close(); 
	}
}
