package oopsdemo2;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 4, 2025
 * Time    :12:12:56 PM
 * Project :CoreJava
 */

public class AggregationDemo2 {

	public static void main(String[] args) {
		Author author = new Author("John", 42, "USA");

		Publisher publisher = new Publisher("Sun Publications","JDSR-III4", "LA");
		Book b = new Book("Java for Begginers", 800, publisher, author);

		b.display();

	}

}
