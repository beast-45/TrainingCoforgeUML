package oopsdemo2;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 3, 2025
 * Time    :4:21:30 PM
 * Project :CoreJava
 * //child class -Single Inheritance -is a relationship
 */

public class Developer extends Employee {

	private String skillSet;
	private String projectName;

	//Generate constructor using fields
	public Developer(int empId, String name, String skillSet, String projectName) {
		super(empId, name);  //invokes parent class constructor by passing employee id and name
		this.skillSet = skillSet;
		this.projectName = projectName;
	}

	// method to display developer details
	public void displayDeveloperDetails() {
		// call parent class method

		System.out.println("Skill Set: " + skillSet);
		System.out.println("Project Name: " + projectName);
	}

}
