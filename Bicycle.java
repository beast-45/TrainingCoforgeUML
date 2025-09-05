package oopsdemo1;

/**
* Author  :Manish.6.Verma
* Date    :Sep 3, 2025
* Time    :10:45:19 AM
* Project :CoreJava
*/

public class Bicycle {
	int gear;
	
	void applyBrake() {
		System.out.println("Applying Brakes.................");
	}
	
	public void startCycling() {
		gear = gear + 1;
		System.out.println("Cycling in gear Number :"+gear);
	}
	public void stopCycling() {
		gear = gear - 1;
		System.out.println("Cycling in gear Number :"+gear);
	}
	public static void main(String[] args) {
		Bicycle sportsBicycle = new Bicycle();
		
		sportsBicycle.startCycling();
		sportsBicycle.applyBrake();
		for(int i=0 ; i<5 ; i++) {
			sportsBicycle.startCycling();
		}
		for(int i=0 ; i<5 ; i++) {
			sportsBicycle.stopCycling();
		}
		sportsBicycle.applyBrake();
	}
}
