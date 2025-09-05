package oopsdemo4;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 5, 2025
 * Time    :4:17:35 PM
 * Project :CoreJava
 */

public abstract class HospitalStaff {

	private String name;
	private String id;
	private String department;



	public HospitalStaff(String name, String id, String department) {
		super();
		this.name = name;
		this.id = id;
		this.department = department;
	}


	public String getName() {
		return name;
	}

	public String getId() {
		return id;
	}

	public String getDepartment() {
		return department;
	}


	// Abstract method - must be implemented by subclasses
	public abstract void performDuties();

	// Concrete method - shared by all subclasses
	public void attendMeeting() {
		System.out.println(name + " is attending a hospital meeting.");
	}

}
