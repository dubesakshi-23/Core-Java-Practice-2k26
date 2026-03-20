//Q4.transport system to calculate delivery charges.

import java.util.*;

interface Transport{
	double calculateCharge(double distance, double weight);
}
abstract class Vehicle{
	String vehicleNo;
	String driverName;
	
	Vehicle(String vehicleNo,String driverName){
		this.vehicleNo = vehicleNo;
		this.driverName = driverName;
	}
	
	abstract double fuelCost(double distance);
}
class Bike extends Vehicle implements Transport{
	
	Bike(String vehicleNo, String driverName){
        super(vehicleNo, driverName);
    }
	
	//Bike → 1 liter per 40 km, price: 110/l
	double fuelCost(double distance){
		double fuelUsed = distance / 40.0;
		return fuelUsed * 110;
	}
	
	public double calculateCharge(double distance, double weight){
        return 5 * distance;
    }
}
class Car extends Vehicle implements Transport{
	
	Car(String vehicleNo, String driverName){
        super(vehicleNo, driverName);
    }
	
	//Car → 1 liter per 15 km
	double fuelCost(double distance){
		double fuelUsed = distance / 15.0;
        return fuelUsed * 110;
	}
	
	public double calculateCharge(double distance, double weight){
        return 10 * distance;
    }
}
class Truck extends Vehicle implements Transport{
	
	Truck(String vehicleNo, String driverName){
        super(vehicleNo, driverName);
    }
	
	//Truck → 1 liter per 6 km
	double fuelCost(double distance){
		double fuelUsed = distance / 6.0;
        return fuelUsed * 110;
	}
	//Truck → 15 × distance + (weight × 2)
	public double calculateCharge(double distance, double weight){
        return (15 * distance) + (weight * 2);
    }
}

public class Q4TransportSystem{
	public static void main(String x[]){
		
		Scanner sc = new Scanner(System.in);
				
		System.out.println("Enter vehicle type (Bike/Car/Truck):");
		String type = sc.nextLine();
		
		System.out.println("Enter Vehicle Number: ");
        String vNo = sc.next();
		
		System.out.println("Enter Driver Name: ");
        String dName = sc.next();
		
		System.out.println("Enter Distance: ");
        double distance = sc.nextDouble();
		
		System.out.println("Enter Weight: ");
        double weight = sc.nextDouble();
		
		Vehicle v = null;
		Transport t = null;

        switch (type.toLowerCase()) {
            case "bike":
                v = new Bike(vNo, dName);
                t = (Transport) v;
                break;

            case "car":
                v = new Car(vNo, dName);
                t = (Transport) v; //type casting betn class & interface (we telling JVM This object (stored in v) is also a Transport)
                break;

            case "truck":
                v = new Truck(vNo, dName);
                t = (Transport) v;
                break;

            default:
                System.out.println("Invalid vehicle type!");
                return;
        }

        double deliveryCharge = t.calculateCharge(distance, weight);
        double fuelCost = v.fuelCost(distance);

        double total = deliveryCharge + fuelCost;

        System.out.println("\n--- Bill Details ---");
        System.out.println("Delivery Charge: " + deliveryCharge);
        System.out.println("Fuel Cost: " + fuelCost);
        System.out.println("Total Amount: " + total);
	}
}