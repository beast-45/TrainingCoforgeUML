package oopsdemo2;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 4, 2025
 * Time    :11:49:28 AM
 * Project :CoreJava
 */

public class Student {
	int rollNo;
	String name;
	Address ad;  //Entity reference => AGGREGATION : has a relationship

	public Student(int rollNo, String name, Address ad) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.ad = ad;
	}

	void display(){
		System.out.println("---------- Student Details ------------");
		System.out.println("Student Id   :"+rollNo );
		System.out.println("Student Name :"+name);

		System.out.println("Address: "+ad.city+" "+ad.state+" "+ad.country+" "+
				ad.pincode);
	}

}
