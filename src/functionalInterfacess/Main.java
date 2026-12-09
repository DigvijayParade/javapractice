package functionalInterfacess;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {

	Testing test = (a , b) ->  System.out.println(a + b) ;
	
	public static void main(String[] args) {
		
		Main m = new Main();
		
		m.test.meth(10, 20);
		
		Predicate<Integer> test = a -> a % 2 == 0 ;
		
		System.out.println(test.test(20));
		
		Function<Integer,Integer>  hmm = i -> i /2 ;
		
		System.out.println(hmm.apply(56));
		
		Consumer<String> cantina = l -> System.out.println(l.toUpperCase());
		
		cantina.accept("java");
		
		Supplier<Double> s = () -> Math.random();
		
		System.out.println(s.get());
		
	}
}
