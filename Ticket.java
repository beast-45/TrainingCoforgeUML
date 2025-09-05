package oopsdemo3;

/**
* Author  :Manish.6.Verma
* Date    :Sep 5, 2025
* Time    :9:58:54 AM
* Project :CoreJava
*/

public class Ticket {
	private String movieName;
    private double price;
    
    public Ticket(String movieName, double price) {
		super();
		this.movieName = movieName;
		this.price = price;
	}

	public void showTicketDetails() {
        System.out.println("Movie: " + movieName);
        System.out.println("Price: " + price);
    }

}
