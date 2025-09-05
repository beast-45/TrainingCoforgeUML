package oopsdemo1;

/**
* Author  :Manish.6.Verma
* Date    :Sep 2, 2025
* Time    :4:42:15 PM
* Project :CoreJava
*/
// Code resuablility : EmployeeTest & CoforgeEmployeeTest is using the same Employee Class
public class CoforgeEmployeeTest {
	public static void main(String[] args) {
		Employee developer = new Employee();
		Employee tester = new Employee();
		Employee sales = new Employee();
		
		developer.inputEmployeeDetails();
		developer.calculateNetSalary();
		developer.displayEmployeeDetails();
		
		tester.inputEmployeeDetails();
		tester.calculateNetSalary();
		tester.displayEmployeeDetails();
		
		sales.inputEmployeeDetails();
		sales.calculateNetSalary();
		sales.displayEmployeeDetails();
	}
}

