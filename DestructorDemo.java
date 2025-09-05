package oopsdemo1;

/**
* Author  :Manish.6.Verma
* Date    :Sep 3, 2025
* Time    :3:08:06 PM
* Project :CoreJava
*/
class Test{
	public void finalize() {
		System.out.println("Object Destroyed and Garbage Collected");
	}
}
public class DestructorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test t1 = new Test();
		Test t2 = new Test();
		Test t3 = new Test();
		Test t4 = new Test();
		
		t1 = null;  //deallocate memory : 
		t2 = null;
		t3 = null;
		t4 = null;
		
		System.gc();
		System.out.println("In the Main Method");

	}

}
