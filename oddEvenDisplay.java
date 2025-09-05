package controlflow;

/**
* Author  :Manish.6.Verma
* Date    :Sep 1, 2025
* Time    :12:51:16 PM
* Project :CoreJava
*  Program to display Odd & Even Numbers between 1-10
 *
 * ODD  EVEN
 * ---  ----
 * 1    2
 * 3    4
 * 5    6
 * 7    8
 * 9    10
*/

public class oddEvenDisplay {

	public static void main(String[] args) {
		System.out.println("ODD     EVEN");
//		for(int i=1 ; i<=5 ; i++) {
//			int n2 = i+i;
//			System.out.println(i+ "       "+n2);
//		}
		int i=1;
		while(i<=5) {
			int n2 = i+i;
			System.out.println(i+ "       "+n2);
			i++;
		}
	}

}
