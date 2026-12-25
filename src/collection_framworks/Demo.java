package collection_framworks;

import java.util.HashSet;
import java.util.Set;

public class Demo {

	public static void main(String[] args) {
		
		Set<String> fr = new HashSet<>(Set.of("Nanu","Gannu","Sonu","Monu","Sam","Dam"));
		

		System.out.println(fr.size());
		
		System.out.println(fr);
		
		System.out.println(fr.contains("Neha"));
		
		for(String s : fr) {
			
			int count = 0 ;
			for(int i = 0 ; i <= s.length() ; i++) {
				
				char ch = s.charAt(i);
				
				if(ch == 'A'||ch == 'E' || ch == 'I'|| ch == 'O'|| ch == 'U'|| ch == 'a'|| ch == 'e'|| ch == 'i'|| ch == 'o'|| ch == 'u') {
					
					count ++;
				}
				
			}
			
			
			if(count > 2) {
				
				fr.remove(s);
			}
		}
		
		
	}
}
