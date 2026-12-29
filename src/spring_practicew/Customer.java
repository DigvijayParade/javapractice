package spring_practicew;



public class Customer {

	private String name ;
	private Address ad ;
	public Customer() {}
	public Customer(String name, Address ad) {
		super();
		this.name = name;
		this.ad = ad;
	}
	@Override
	public String toString() {
		return "Customer [name=" + name + ", ad=" + ad + "]";
	}
	
}
