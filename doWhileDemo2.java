package controlflow;

import java.util.Scanner;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 1, 2025
 * Time    :2:22:07 PM
 * Project :CoreJava
 */

public class doWhileDemo2 {

	public static void main(String[] args) {
		int i=20;
		do {
			System.out.println(i+"\t");
			i+=1;
		}while(i<=50);
		System.out.println("********************Guess Names**************************");
		String guess;
		Scanner scanner = new Scanner(System.in);
		do {
			System.out.println("Guess My Name : ");
			guess = scanner.next();

		}while(!"James".equals(guess));
		System.out.println("Gongrats, You guessed the name correctly!!!!"+guess);
		scanner.close();
	}

}
