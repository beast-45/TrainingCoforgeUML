package controlflow;
import java.util.Scanner;
/**
* Author  :Manish.6.Verma
* Date    :Sep 1, 2025
* Time    :10:22:04 AM
* Project :CoreJava
*/
//program to find the greatest among 3 numbers 
public class greatest3 {

	public static void main(String[] args) {
        int num1, num2 , num3;

        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter 3 Numbers :");
        num1=scanner.nextInt();
        num2=scanner.nextInt();
        num3=scanner.nextInt();
        
        if(num1 > num2 && num1 > num3) {
        	System.out.println(num1+" is the greatest number");
        }else if(num2 > num3) {
        	System.out.println(num2+" is the greatest");
        }else if(num1 == num2 && num2 == num3){
        	System.out.println("All numbers are equal");
        }else {
        	System.out.println(num3+" is the greatest");
        }
		scanner.close();
	}

}
