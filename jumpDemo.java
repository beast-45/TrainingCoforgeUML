package controlflow;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 1, 2025
 * Time    :3:27:36 PM
 * Project :CoreJava
 */

public class jumpDemo {

	public static void main(String[] args) {
		int i,j;

		System.out.println("Break Demo");
		for (i=1;i<=25;i++){
			if(i==15) break; // Terminates the Loop
			System.out.print(i+" ");
		}
		System.out.println();
		System.out.println("Continue Demo");
		for (j=100;j>=75;j--){
			if(j==90)continue; // Skips the current Iteration in the Loop
			System.out.print(j+" ");
		}
		for(int a=0 ; a<3 ; a++) {
			for(int b=0 ; b<3 ;b++) {
				System.out.print(b);
			}
			System.out.println();
		}
	}

}
