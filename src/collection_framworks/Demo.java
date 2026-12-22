package collection_framworks;

import java.util.HashSet;
import java.util.Set;

public class Demo {

	public static void main(String[] args) {
		
		Set<String> fr = new HashSet<>(Set.of("Nanu","Gannu","Sonu","Monu"));
		

		System.out.println(fr.size());
		
		System.out.println(fr);
		
		System.out.println(fr.contains("Neha"));
		
		
	}
}
