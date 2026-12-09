package functionalInterfacess;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {

	
	public static void main(String[] args) {
		
		
		Employee e1 = new Employee(101,"Nanu","DEvops",150000);
		Employee e2 = new Employee(102,"Ganu","IT",50000.25);
		Employee e3 = new Employee(103,"Sonu","Matrketing",10000.25);
		Employee e4 = new Employee(104,"Monu","DEvops",25000.00);
		
		Predicate<Employee> worthy = e -> e.getSlary() > 60000.0 && e.getDepartment().equalsIgnoreCase("IT");
		
		System.out.println(worthy.test(e4));
		System.out.println(worthy.test(e3));
		System.out.println(worthy.test(e2));
		System.out.println(worthy.test(e1));
		
		System.out.println("////////////////////////////////////////");
		Function<Employee,String> getingName = e -> e.getName();
		
		System.out.println(getingName.apply(e4));
		System.out.println(getingName.apply(e3));
		System.out.println(getingName.apply(e2));
		System.out.println(getingName.apply(e1));
		
		System.out.println("//////////////////////////////////////////");
		
		Consumer<Employee> raise = (e) -> {e.setSlary(e.getSlary()*10);} ;
		
		raise.accept(e4);
		raise.accept(e3);
		raise.accept(e2);
		raise.accept(e1);
		
		System.out.println(e1.getSlary());
		System.out.println(e2.getSlary());
		System.out.println(e3.getSlary());
		System.out.println(e4.getSlary());
		
		Supplier send = () -> new Employee();
		
	}
}
