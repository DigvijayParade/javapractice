package collection_framworks;

import java.util.ArrayList;
import java.util.List;

public class Testing {

	public static void main(String[] args) {
		
		List<String> jsList = new ArrayList<>();
		
		jsList.add("Nanu");
		jsList.add("Ganu");
		jsList.add("Monu");
		jsList.add("Sonu");
		jsList.add("Banu");
		
		jsList.add(2, "Tannu");
		
		System.out.println(jsList);
		
		jsList.remove(3);
		
		
		System.out.println(jsList);
		
		
	}
}
