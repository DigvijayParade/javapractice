package stream_api;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DataFilter {
	
	public static void main(String[] args) {
		
	
		List<CustomerOrder> orders = Arrays.asList(
			    new CustomerOrder(101, "Nanu", "DELIVERED", 4500.0),
			    new CustomerOrder(102, "Ganu", "PENDING", 1200.0),
			    new CustomerOrder(103, "Sonu", "DELIVERED", 8200.0),
			    new CustomerOrder(104, "Monu", "CANCELLED", 3000.0),
			    new CustomerOrder(105, "Raju", "DELIVERED", 1500.0),
			    new CustomerOrder(106, "Pappu", "PENDING", 6400.0)
			);
		
		
		double total = orders.stream()
						.filter(o -> o.getStatus().equalsIgnoreCase("DELIVERED"))
						.mapToDouble(CustomerOrder::getAmount)
						.sum();
		
		System.out.println(total);
		
		CustomerOrder o1 = orders.stream()
							.filter(o -> o.getStatus().equalsIgnoreCase("PENDING"))
							.findAny()
							.orElse(null);
		
		System.out.println(o1);
		
		Map<String,Long> some = orders.stream()
								.collect(Collectors.groupingBy(CustomerOrder::getStatus,Collectors.counting()));
		
		System.out.println(some);
				
	}

}
