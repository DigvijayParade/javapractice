package collection_framworks;

import java.util.ArrayList;
import java.util.List;

public class Something {
	
	public static void main(String[] args) {
		
		ArrayList<String> some = new ArrayList<>();
		some.addAll(List.of("Nanu", "Gannu", "Sonu", "Monu"));
		
		some.get(0);
		System.out.println(some.indexOf("Gannu"));
		some.addAll(0, some);
		System.out.println(some.indexOf(some));
		
	}
}

