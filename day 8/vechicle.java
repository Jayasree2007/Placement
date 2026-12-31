package placement.java;

public class vechicle {
	private int vehicleid;
	private String brand;
	private String model;
	private String type;
	private double rentalprice;
	private boolean isAvailable = true;
	
	vechicle(){
		vehicleid = 0;
		brand = "unknown";
		model = "nil";
		type = "nil";
		rentalprice =0.0;
		isAvailable = false;
		
	}
	vechicle(int vechicleid, String brand,String model,String type,double rentalprice,boolean isAvailable){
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
	
	
	

	void display() {
		System.out.println("vehicle id: "+vehicleid);
		System.out.println("vehicle brand: "+brand);
		System.out.println("vehicle model: "+model);
		System.out.println("vehicle type: "+type);
		System.out.println("vehicle rentalprice: "+rentalprice);
		System.out.println("vehicle available: "+isAvailable);
		
		
	}

}
--------------------------

public class Bike {
	public static void main(String[] args) {
		
		vechicle m1 = new vechicle();
		
		vechicle v2 = new vechicle(140, "Tata", "RN5", "Bike", 5000.0, true);
		m1.display();
		v2.display();
		//setter method
		System.out.println(m1.getVehicleid());
		System.out.println(m1.getBrand());
		
		System.out.println(m1.getModel());
		
		System.out.println(m1.getRentalprice());
		System.out.println(m1.getType());
		
		
	}

}
