package oopsdemo2;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 4, 2025
 * Time    :9:54:55 AM
 * Project :CoreJava
 * Multi Level Inheritance  
 *  Account  --- > SavingsBank ---> AccountDetails
 *  child class of Savings Bank
 */

public class AccountDetails extends SavingsBank{
	int withdrawl,deposit,finalBalance;

	public AccountDetails(int accNo, String name, int min_Bal, int balance, int deposit, int withdrawl,
			int finalBalance) {
		super(accNo, name, min_Bal, balance);
		this.withdrawl = withdrawl;
		this.deposit = deposit;
		this.finalBalance = finalBalance;
	}

	void display(){
		super.display(); // invokes savings bank display()method
		System.out.println ("Deposit: "+deposit);
		System.out.println ("Withdrawals: "+withdrawl);
		finalBalance=(balance+deposit)-withdrawl;
		System.out.println("Final Balance:" + finalBalance);
	}


}
