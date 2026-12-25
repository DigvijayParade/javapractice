package collection_framworks;

import java.util.LinkedList;

public class LinkPr {

	public static void main(String[] args) {
		
		LinkedList<String> line = new LinkedList<String>();
		
		line.add("Aman");
		line.add("Priya");
		line.add("Rohan");
		line.addFirst("VIP");
		line.addLast("LastGuy");
		System.out.println(line.getFirst());
		System.out.println(line.getLast());
		line.removeFirst();
		line.removeLast();
		System.out.println(line.poll());
		line.poll();
		line.offer("Something");
		System.out.println(line);
		System.out.println(line.indexOf("Something"));
		System.out.println(line.indexOf("Rohan"));
}
}
