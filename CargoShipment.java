package oopsdemo3;

/**
 * Author  :Manish.6.Verma
 * Date    :Sep 5, 2025
 * Time    :2:53:19 PM
 * Project :CoreJava
 */

public class CargoShipment {
	private String shipmentId;
	private String sender;
	private String receiver;
	private double weight;   // in kg
	private String destination;
	private String cargoType;

	//CONSTRUCTOR 1
	public CargoShipment(String shipmentId,  String destination) {
		super();
		this.shipmentId = ;
		this.weight = 0.0;
		this.destination = destination;
		this.cargoType = "General";
	}

	//CONSTRUCTOR 2
	public CargoShipment(String shipmentId, String sender, String receiver, double weight) {
		super();
		this.shipmentId = shipmentId;
		this.sender = sender;
		this.receiver = receiver;
		this.weight = weight;
		this.cargoType = "General";
	}

	//CONSTRUCTOR 3
	public CargoShipment(String shipmentId, String sender, String receiver, double weight, String destination,
			String cargoType) {
		super();
		this.shipmentId = shipmentId;
		this.sender = sender;
		this.receiver = receiver;
		this.weight = weight;
		this.destination = destination;
		this.cargoType = cargoType;
	} 
    public void showShipmentDetails() {
        System.out.println("--- Shipment Details ---");
        System.out.println("Tracking Number: " + this.shipmentId);
        System.out.println("Customer Name: " + this.sender);
        System.out.println("Current receiver: " + this.receiver);
        System.out.println("Estimated weight: " + this.weight);
        System.out.println("------------------------");
    }
	
}








}
