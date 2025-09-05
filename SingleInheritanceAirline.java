package oopsdemo2;

/**
* Author  :Manish.6.Verma
* Date    :Sep 3, 2025
* Time    :4:54:30 PM
* Project :CoreJava
*/

public class SingleInheritanceAirline {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AirlineBooking booking1 = new AirlineBooking("James Gosling",32,"FG75883498");
		
		booking1.bookTicket();
		booking1.displayPassengerDetails();
		booking1.displayBookingDetails();
		
		//create booking
		
		AirlineBooking booking2 = new AirlineBooking("Ron",32,"yr84848");
		booking2.bookTicket();
		booking2.displayPassengerDetails();
		booking2.displayBookingDetails();  
	}
}
