package oopsdemo1;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 3, 2025
 * Time    :10:52:56 AM
 * Project :CoreJava
 */
class Faculty{
	int empId;
	String name;

	public void setData(int c,String d){
		this.empId=c;
		this.name=d;
	}

	public void showData(){
		System.out.print("EmpId = "+empId + "  " + " Employee Name = "+name);
		System.out.println();
	}
}
public class ArrayofObjectsDemo {
	public static void main(String[] args) {
		Faculty[] obj = new Faculty[5];
		for(int i=0 ; i<5 ; i++) {
			obj[i] = new Faculty();
		}
		obj[0].setData(1, "Sam");
		obj[1].setData(2, "Mac");
		obj[2].setData(3, "Bin");
		obj[3].setData(4, "Fin");
		obj[4].setData(5, "Ron");
		System.out.println("-----------FACULTY DETAILS----------");
		for(int i=0 ; i<5 ; i++) {
			obj[i].showData();
		}
		System.out.println("-----------------------------------");
		
	}

}
