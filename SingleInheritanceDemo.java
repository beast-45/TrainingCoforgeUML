package oopsdemo2;

/**
* Author  :Manish.6.Verma
* Date    :Sep 3, 2025
* Time    :4:30:23 PM
* Project :CoreJava
*/

public class SingleInheritanceDemo {
	public static void main(String[] args) {
		Developer d1 = new Developer(101,"James Gosling","JDBC","Santender Bank");
		Developer d2 = new Developer(102,"Sam Peterson","Spring fremework","Virgin Atlantic");
		
		d1.display();
		d1.displayDeveloperDetails();
		
		d2.display();
		d2.displayDeveloperDetails();
		
		Employee e1 = new Employee(106,"Mike");
		e1.display();
		
		
	}

}
