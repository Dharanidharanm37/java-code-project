package vehicles;

class vehicle{
	String brand;
	String year;
	void startengine() {
		System.out.println("engine starts");
	}
}

class car extends vehicle{
	String fueltype;
	void startengine() {
		System.out.println("car engine starts");
	}
	void drive() {
		System.out.println("car driving");
	}
}
class truck extends vehicle{
	int loadcapacity;
	void startengine() {
		System.out.println("truck engine starts");
	}
	void haul(){
		System.out.println("truck is hauling");
	}
}

public class mainclass {

	public static void main(String[] args) {
		truck t1=new truck();
		car c1=new car();
		
		t1.loadcapacity=10000;
		t1.brand="tata";
		t1.year="2020";
		c1.brand="maruti";
		c1.year="2026";
		c1.fueltype="petrol";
		
		System.out.println(t1.loadcapacity);
		System.out.println(t1.brand);
		System.out.println(t1.year);
		System.out.println(c1.fueltype);
		System.out.println(t1.brand);
		System.out.println(t1.year);
	}

}
