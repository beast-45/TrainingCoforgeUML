package controlflow;

import java.util.Scanner;

/**
* Author  :Manish.6.Verma
* Date    :Sep 1, 2025
* Time    :12:39:38 PM
* Project :CoreJava
* Program to find Sum of Series . 1+2+3+ .....+n
*/

public class sumofSeries {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i=1,n,sum=0;
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter Value of N : ");
        n=scanner.nextInt();
        scanner.close();
        
        while(i<=n) {
        	sum += i;
        	i++;
        }
        System.out.println("The sum of the series of "+n+" is : "+sum);
	}

}
