package functionalInterfacess;

import java.util.Arrays;
import java.util.List;

public class Main {

	
	public static void main(String[] args) {
		
		
		List<Employee> employees = Arrays.asList(
			    new Employee(101, "Nanu", "DevOps", 150000.0),
			    new Employee(102, "Ganu", "IT", 55000.0),
			    new Employee(103, "Sonu", "Marketing", 30000.0),
			    new Employee(104, "Monu", "DevOps", 25000.0),
			    new Employee(105, "Raju", "IT", 85000.0),
			    new Employee(106, "Pappu", "IT", 40000.0)
			);
		
		List<Employee> empList = employees.stream()
									.filter(e -> e.getDepartment().equalsIgnoreCase("It"))
									.toList();
		
		
		List<String> something = employees.stream()
								.filter(e -> e.getSlary() > 50000.00)
								.map(e -> e.getName())
								.toList();
		
		Long count = employees.stream()
						.filter(e -> e.getSlary() >= 40000.00)
						.count();
		
		System.out.println(empList);
		System.out.println("/////////////////////////////////////");
		System.out.println(something);
		System.out.println("//////////////////////////////////////");
		System.out.println(count);
	}
}
