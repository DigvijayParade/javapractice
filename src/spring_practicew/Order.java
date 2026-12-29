package spring_practicew;



public class Order {

	private int orderId ;
	private Customer cus ;
	public Order() {}
	public Order(int orderId, Customer cus) {
		super();
		this.orderId = orderId;
		this.cus = cus;
	}
	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", cus=" + cus + "]";
	}
	
}
