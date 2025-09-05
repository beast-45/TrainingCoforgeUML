package basics;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
/**
 * Author  :Manish.6.Verma
 * Date    :Aug 30, 2025
 * Time    :11:25:56 AM
 * Project :CoreJava
 */

public class Arithmetic {
	public static void main(String[] args) throws IOException {
		//declaration of variables
		int a,b,sum,sub,mul;
		float div;

		//Buffered reader for input
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); 

		//Input Elements
		System.out.println("Enter 2 Numbers : ");
		a = Integer.parseInt(br.readLine());
		b = Integer.parseInt(br.readLine());

		//Process
		sum = a+b;
		sub = a-b;
		mul = a*b;
		div = (float)a/b;

		//Print the output:
		System.out.println("-------------------------------------------------");
		System.out.println("The sum of 2 number is : " + sum);
		System.out.println("The difference of 2 number is : " + sub);
		System.out.println("The product of 2 number is : " + mul);
		System.out.println("The product of 2 number is : " + div);
		System.out.println("-------------------------------------------------");
	}
}
