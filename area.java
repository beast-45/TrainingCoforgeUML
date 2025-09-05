package basics;
/**
 * This program calculates the area of the circle
 * It demonstrates the use of variables , arithmetic expressions and console output in Java
 */
public class area {

	public static void main(String[] args) {
		double radius = 7.5;
		double area;
		final double PI = 3.14159;

		area = PI * radius * radius;
		System.out.println("The area of the circle is : " + area);
	}
}
