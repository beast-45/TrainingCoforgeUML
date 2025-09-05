package arraysdemo;

/**
* Author  :Manish.6.Verma
* Date    :Sep 2, 2025
* Time    :11:56:58 AM
* Project :CoreJava
*/

public class matrixAddition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [][] matrix1 = {
				{1,2,3},
				{4,5,6}
		};
		int [][] matrix2 = {
				{7,8,8},
				{9,10,11}
		};
		
		int rows = matrix1.length;
		int cols = matrix1[0].length;
		int [][] result = new int[rows][cols];
		for(int i=0 ; i<rows ; i++) {
			for(int j=0 ; j<cols ; j++) {
				result[i][j] = matrix1[i][j] + matrix2[i][j];
			}
		}
		for(int i=0 ; i<rows ; i++) {
			for(int j=0 ; j<cols ; j++) {
				System.out.print(result[i][j] + " ");
			}
			System.out.println();
		}
		
	}

}
