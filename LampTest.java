package oopsdemo1;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 3, 2025
 * Time    :10:33:06 AM
 * Project :CoreJava
 * Java Program to implement instance class & main class in a Single file

 */
class Lamp{
	//stores the state of the light 
	//true -> on
	//false -> off
	boolean isOn;
	//Method to turn on the light 
	void turnOn(Lamp l) {
		this.isOn = true;
		System.out.println("is+ "+l+" light on? "+isOn);
	}
	//Method to turn off the light
	void turnOff() {
		this.isOn = false;
		System.out.println("is light on? "+isOn);
	}
}

public class LampTest {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Lamp led = new Lamp();
		Lamp halogen = new Lamp();
		
		// switch on Led and halogen
		
		led.turnOn(led);
		halogen.turnOn(halogen);
		
		// switch off led and lamp
		
		led.turnOff();
		halogen.turnOff();
	}

}
