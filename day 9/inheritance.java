public class vechicle {
	private int vehicleid;
	private String brand;
	private String model;
	private String type;
	private double rentalprice;
	private boolean isAvailable ;
	
	vechicle(){
		vehicleid = 0;
		brand = "unknown";
		model = "nil";
		type = "nil";
		rentalprice =0.0;
		isAvailable = false;
		
	}
	vechicle(int vehicleid, String brand,String model,String type,double rentalprice,boolean isAvailable){
		this.vehicleid =vehicleid;
		this.brand =brand;
		this.model=	model;
		this.type =type;
		this.rentalprice =rentalprice;
		this.isAvailable =isAvailable ;
	}
	//getter method
	public int getVehicleid() {
		return vehicleid;
		
	}
	public String getBrand() {
		return brand;
		
	}
	public String getModel() {
		return model;
		
	}
	public double getRentalprice() {
		return rentalprice;
		
	}
	public String getType() {
		return type;
		
	}
	
	public void setVehicleid(int vehicleid) {
		if(vehicleid > 0) {
			this.vehicleid = vehicleid;	
		}
		else {
			System.out.println("invalid");
		}
	}
	public void setRentalprice(int rentalprice) {
		if( rentalprice > 0) {
			this. rentalprice =  rentalprice;
			
		}
		else {
			System.out.println("invalid");
		}
	}
	
	
	

	void display() {
		System.out.println("vehicle id: "+vehicleid);
		System.out.println("vehicle brand: "+brand);
		System.out.println("vehicle model: "+model);
		System.out.println("vehicle type: "+type);
		System.out.println("vehicle rentalprice: "+rentalprice);
		System.out.println("vehicle available: "+isAvailable);
		
		
	}

}


-----------------------------------------------

package placement.java;

public class car extends vechicle {

	int seatingCapacity;
	String fuelType;
    car(int vechicleid, String brand,String model,String type,double rentalprice,boolean isAvailable,int seatingCapacity,String fuelType){
    	super(vechicleid, brand,model,type, rentalprice, isAvailable);
    	this.seatingCapacity = seatingCapacity;
    	this.fuelType = fuelType;
    }
    
    void displaycardetails(){
    	super.display();
    	System.out.println(seatingCapacity);
    	System.out.println(fuelType);
    	
    	
    }
}
--------------------------------------------------

public class bike2 extends vechicle{
	int enginecapacity;
	String biketype;
	bike2(int vechicleid, String brand,String model,String type,double rentalprice,boolean isAvailable,int enginecapacity,String biketype){
		super(vechicleid, brand,model,type, rentalprice, isAvailable);
		this.enginecapacity = enginecapacity;
		this.biketype = biketype;
		
	}
	
	void displayBikeDetails() {
	    super.display();
	    System.out.println(enginecapacity);
	    System.out.println(biketype);
	}
	

}
----------------------------------------------------------
public class Bike {
	public static void main(String[] args) {
		
		car c1 = new car(101, "Rnfive", "XL", "Car", 300.00, true, 5, "Petrol");
		car c2 = new car(1031, "Five", "XL", "Car", 300.00, true, 4, "Diesel");
		bike2 v2 = new bike2(140, "Tata", "RN5", "Bike", 5000.0, true, 150, "Sports");
		bike2 v3 = new bike2(1430, "TATA", "RN5", "Bike", 50040.0, true, 200, "Normal");
		
		
		c1.displaycardetails();
		c2.displaycardetails();

		v2.displayBikeDetails();
		v3.displayBikeDetails();
		
		
	}

}
