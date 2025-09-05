package oopsdemo3;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 5, 2025
 * Time    :12:07:25 PM
 * Project :CoreJava
 */

public class HomeLoan  {
	private String customerName;
	private double loanAmount;
	private final double PROCESSING_FEE;  // final variable (unique per customer, must be initialized once - no need o initialize rn, can be initialized during the runtime)
	
	public HomeLoan(String customerName, double loanAmount, double pROCESSING_FEE) {
		super();
		this.customerName = customerName;
		this.loanAmount = loanAmount;
		PROCESSING_FEE = pROCESSING_FEE;
	}
	

	 public void showLoanDetails() {
	        System.out.println("Customer: " + customerName);
	        System.out.println("Loan Amount: " + loanAmount);
	        System.out.println("Processing Fee: " + PROCESSING_FEE);
	    }

}
