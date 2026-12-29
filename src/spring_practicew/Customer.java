package spring_practicew;



public class Customer {

	private String name ;
	private Address homeAddress ;
	private Address officeAdress ;
	public Customer() {}
	public Customer(String name, Address ad ,Address ad1) {
		super();
		this.name = name;
		this.homeAddress = ad;
		this.officeAdress = ad1 ;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Address getHomeAddress() {
		return homeAddress;
	}
	public void setHomeAddress(Address ad) {
		this.homeAddress = ad;
	}
	public Address getOfficeAdress() {
		return officeAdress;
	}
	public void setOfficeAdress(Address officeAdress) {
		this.officeAdress = officeAdress;
	}
	@Override
	public String toString() {
	    return "Customer [name=" + name + ", homeAddress=" + homeAddress + ", officeAdress=" + officeAdress + "]";
	}
	
}
