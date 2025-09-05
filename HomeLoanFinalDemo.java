package oopsdemo3;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 5, 2025
 * Time    :12:10:07 PM
 * Project :CoreJava
 */

public class HomeLoanFinalDemo {
	public static void main(String[] args) {

		RBI rbi = new RBI();
//		rbi.showRBIGuidelines();

		//creating customer home loans

		HomeLoan loan1 = new HomeLoan("Alice",3000000,10000);
		HomeLoan loan2 = new HomeLoan("Bob",5000000,10000);

		loan1.showLoanDetails();
		System.out.println("------------------------");
		loan2.showLoanDetails();

		// ❌ ERROR if you try to modify final variable
		// RBI.MIN_HOME_LOAN_RATE = 7.0;  // Not allowed
		// loan1.PROCESSING_FEE = 20000;  // Not allowed

	}

}
