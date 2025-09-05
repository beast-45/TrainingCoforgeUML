package oopsdemo2;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 4, 2025
 * Time    :9:51:16 AM
 * Project :CoreJava
 * // Child class of Account
 */

public class SavingsBank extends Account {
	private int min_Bal;    // can access only within the class
	protected int balance; // can access within the class & in the sub class

	//Constructor
	public SavingsBank(int accNo, String name, int min_Bal, int balance) {
		super(accNo, name);
		this.min_Bal = min_Bal;
		this.balance = balance;
	}

	void display()
	{
		super.display(); // invoke super class method
		System.out.println ("Minimum Balance: "+min_Bal);
		System.out.println ("Saving Balance: "+balance);
	}
}
