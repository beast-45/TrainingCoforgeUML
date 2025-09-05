package oopsdemo3;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 4, 2025
 * Time    :4:37:00 PM
 * Project :CoreJava
 */

public class StockTrading extends Trading {

	public StockTrading(double tradeAmount) {
		super(tradeAmount);
	}

	@Override
	public void tradeDetails() {
		System.out.println("Stock Trading: Investing in company shares.");
		System.out.println("Amount invested = " + tradeAmount);
	}

	@Override
	public double calculateProfitLoss() {
		//ASSUME 10% PROFIT
		return tradeAmount * 0.10;

	}
}
