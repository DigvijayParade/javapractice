package stream_api;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

	public static void main(String[] args) {
		
		List<Productss> products = Arrays.asList(
			    new Productss(1, "Mechanical Keyboard", "Electronics", 4500.0, true),
			    new Productss(2, "Gaming Mouse", "Electronics", 2200.0, true),
			    new Productss(3, "Office Chair", "Furniture", 12000.0, false),
			    new Productss(4, "USB-C Hub", "Accessories", 1500.0, true),
			    new Productss(5, "27-inch Monitor", "Electronics", 18500.0, false),
			    new Productss(6, "Laptop Stand", "Accessories", 900.0, true)
			);
		
		List<Productss> pdList = products.stream()
								.filter(p -> p.isInStock())
								.sorted(Comparator.comparing(Productss::getPrice))
								.toList();
		
		System.out.println(pdList);
		
		
		List<String> some = products.stream()
							.filter(p -> p.getCategory().equalsIgnoreCase("Electronics"))
							.map(p -> p.getName())
							.toList();
		
		System.out.println(some);
		
		
		Map<String, List<Productss>> grouped = products.stream()
												.collect(Collectors.groupingBy(Productss::getCategory));
		
		System.out.println(grouped);
	}
}
