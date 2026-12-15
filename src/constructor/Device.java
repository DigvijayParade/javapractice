package constructor;

public class Device {

	String brand ;
	int warrantyYears ;
	
	public Device () {
		
		brand = "Generic" ;
		warrantyYears = 1 ;
	}
	
	public Device(String brand ,int warrantyYears) {
		
		this.brand =  brand ;
		this.warrantyYears = warrantyYears ;
		
	}
	public Device (Device other ) {
		
		this.brand =  other.brand ;
		this.warrantyYears = other.warrantyYears ;
	}
	public void showDeviceInfo() {
		
		System.out.println(this.brand);
		System.out.println(this.warrantyYears);
	}
	
	public static void main(String[] args) {
		
		Device d1 = new Device();
		System.out.println(d1.brand);
		System.out.println(d1.warrantyYears);
		System.out.println("//////////////////////");
		Device d2 = new Device("Apple",2);
		System.out.println(d2.brand);
		System.out.println(d2.warrantyYears);
		System.out.println("//////////////////////");
		Device d3 = new Device(d2);
		System.out.println(d3.brand);
		System.out.println(d3.warrantyYears);
		System.out.println("//////////////////////");
	}
}
