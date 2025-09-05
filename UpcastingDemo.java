package oopsdemo3;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 5, 2025
 * Time    :9:47:53 AM
 * Project :CoreJava
 */

public class UpcastingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Product product;

		//product object refers to book object

		product = new Book("Java Programming",450,"James Gosling"); //upCasting
		System.out.println("---------------BOOK DETAILS---------------------");
		product.display();
  

		//Switching from one implementation to another is easy
		product=new Laptop("IdeaPad",60000.00,"Lenova"); //UpCasting
		System.out.println("------------- Laptop Details --------------");
		product.display();//Dynamic Binding

		product =new Book("Python Made Easy",650,"Balaguruswamy"); //UpCasting
		System.out.println("------------- Book Details --------------");
		product.display(); //Dynamic Binding
		
		 //Access default variable from Test class
        Test t1=new Test(100,200,45,600);
        Test2 t2=new Test2(200,200,15,550);
        System.out.println("Default variable form Test Class : "+t1.a);
        System.out.println("Default variable form Test Class : "+t2.a);
        t2.print();

	}

}
