package oopsdemo3;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 5, 2025
 * Time    :11:30:51 AM
 * Project :CoreJava
 */
class Count{
	private static int cnt;
	private int a;

	Count(){
		cnt++;
		a = 100;
	}

	public static void display() {
		System.out.println("The number of objects created : " + cnt);
//		a = a+10; // instance variables can't be used in static methods 
	}

	public void print(){
		System.out.println("Instance Method Variable : "+a);
	}
}
public class StaticDemo {
	public static void main(String[] args) {
		Count c1 = new Count();
		Count c2 = new Count();
		Count c3 = new Count();
		Count c4 = new Count();
		
		c1.print();
		Count.display();
	}

}
