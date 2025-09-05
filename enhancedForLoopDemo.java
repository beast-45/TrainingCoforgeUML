package arraysdemo;

/**
* Author  :Manish.6.Verma
* Date    :Sep 2, 2025
* Time    :9:39:55 AM
* Project :CoreJava
* Enhanced for loop and normal array iteration
*/

public class enhancedForLoopDemo {
	public static void main(String[] args) {
		//defining an array of strings
		String arr[] = {"Ron","Harry","snape","Dumbledore","Voldemort","James"};
		//for each loop
		System.out.println("Harrryyyy potter main characters : \n");
		for(String str : arr) {
			System.out.print(str+" ");
		}
		System.out.println();
		//for loop on index
		for(int i=0 ; i<arr.length ; i++) {
			System.out.print(arr[i]+" ");
		}
	}

}
