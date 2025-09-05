package controlflow;

/**
* Author  :Manish.6.Verma
* Date    :Sep 1, 2025
* Time    :4:08:19 PM
* Project :CoreJava
*/

public class nestedLoopDemo1 {

	public static void main(String[] args) {
		for(int i=1 ; i<=5 ; i++) {
			for(int j=1 ; j<=i ; j++) {
				System.out.print("*"+" ");
			}
			System.out.println();
		}
		System.out.println();
		System.out.println("------------------");
		System.out.println();
		int rows = 5;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= 2 * i - 1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }
	}
}
