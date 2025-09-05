package oopsdemo2;

/**
* Author  :Manish.6.Verma
* Date    :Sep 4, 2025
* Time    :11:53:23 AM
* Project :CoreJava
*/

public class AggregationDemo1 {
	public static void main(String[] args) {
		Address ad1 = new Address("Bengaluru","Karnataka","India",566016);
		Address ad2 = new Address("Prague","Austria","Czech Republix",777777);
		
		Student s1 = new Student(101,"Ravi",ad1);
		Student s2 = new Student(101,"Mike",ad2);
		
		s1.display();
		s2.display();
	}

}
