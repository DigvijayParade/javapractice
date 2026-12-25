package collection_framworks;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Its {

	public static void main(String[] args) {
		
		ArrayList<String> fr = new ArrayList<>(List.of(
			"Nanu", "Gannu", "Sam", "Sam", "Neha", "Raj", "Monu", "Nanu"
		));
		
//		for(int i = 0 ; i < fr.size();i++) {
//			
//			if(fr.get(i).equalsIgnoreCase("Sam")) {
//				
//				fr.remove(i);
//			}
//		}
//		System.out.println(fr);
//		
//		for (String s : fr) {
//	    if (s.equalsIgnoreCase("Sam")) {
//	        fr.remove(s); // throws ConcurrentModificationException
//	    }
//	}
		
		Iterator <String>it = fr.iterator();
		
		while(it.hasNext()) {
			
			if(it.next().equalsIgnoreCase("Sam")) {
			it.remove();
			}
			
		}
		System.out.println(fr);
		
	}
}