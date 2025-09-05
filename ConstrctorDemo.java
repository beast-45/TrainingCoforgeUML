package oopsdemo1;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 3, 2025
 * Time    :11:48:55 AM
 * Project :CoreJava
 * Constructor is a special method with the same name of a class, 
 * which initializes an Object properties.
 * Same name as the class and no return type.
 * Special Method invoked whenever an instance/object of a given class is created.
 */

public class ConstrctorDemo {
	int id;
	String name;
	float salary;
	public ConstrctorDemo() {
		super();
		System.out.println("I am implicit constructor");
		id = 101;
		name = "Mike";
		salary = 5000;
	}
	// generate Constructor with arguments
	// Source Menu -> Generate Constructor using Fields
	// --> Select All --> Generate Button
	public ConstrctorDemo(int id, String name, float salary) {
		super();
		System.out.println("I am parameterized constructor");
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	void display() {
		System.out.println(this.id + " " + this.name + " " + this.salary);
	}
	public static void main(String[] args) {
		ConstrctorDemo cd1 = new ConstrctorDemo();
		ConstrctorDemo cd2 = new ConstrctorDemo(102,"John",2000);
		ConstrctorDemo cd3 = new ConstrctorDemo(103,"Eva",20000);
		
		cd1.display();
		cd2.display();
		cd3.display();
		
		
	}
}
