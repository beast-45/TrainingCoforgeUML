package oopsdemo1;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 3, 2025
 * Time    :12:42:48 PM
 * Project :CoreJava
 * Java program to perform addition of 2 Times
 * t1 --> 12 : 45 :55 
 * t2 --> 10 : 30 :30
 *        23    16 :25
 * 
 * t1 + t2
 *   if sec> 60 .. mins should be incremented & sec -60,,
 *   if min> 60  ... hrs should be incremented & min -60
 */

public class Time {
	private int hrs,min,sec;

	public Time(int hrs, int min, int sec) {
		super();
		this.hrs = hrs;
		this.min = min;
		this.sec = sec;
	}
	void add(Time t) {
		if((this.sec + t.sec) > 60) {
			this.min+=1;
			this.sec = (this.sec+t.sec)-60; 
		}
		if((this.min + t.min) > 60) {
			this.hrs += 1;
			this.min = (this.min+t.min)-60;
		}
		this.hrs += t.hrs;
	}
	public void display(Time t1 , Time t2) {
		System.out.println("Time 1 is : " + t1.hrs + " : " + t1.min + " : " + t1.sec);
		System.out.println("Time 2 is : " + t2.hrs + " : " + t2.min + " : " + t2.sec);
		t1.add(t2);
		System.out.println("The addition of 2 times " + this.hrs + " : " + this.min + " : " + this.sec);
	}
}
