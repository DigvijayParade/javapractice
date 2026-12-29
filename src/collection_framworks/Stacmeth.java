package collection_framworks;

import java.util.Scanner;
import java.util.Stack;

public class Stacmeth {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		Stack<String> s = new Stack();
		
		System.out.println("Enter choice");
		int n = sc.nextInt();
		int choice ;
	do {
		System.out.println("Menu :");
		System.out.println("1. for adding the element");
		System.out.println("2. for removing the element");
		System.out.println("3. checking the top element");
		System.out.println("4. to exit");
		System.out.println("5. to display all the elements");
		
		System.out.println("Enter the number");
		choice = sc.nextInt();
		
		switch (choice) {
		case 1: 
			System.out.println("Add elements how much u want add!! :");
			int numOFele = sc.nextInt();
			for(int i = 0 ; i <= numOFele ; i++) {
				
				s.push(sc.nextLine());
			}
			break;
		
		case 2 :
			s.pop();
			break;
			
		case 3 : 
			System.out.println(s.peek());
			break ;
			
		case 4 :
			return ;
			
		case 5 :
			for(String str : s) {
				System.out.println(s);
			}
		default:
			throw new IllegalArgumentException("Unexpected value: " + choice);
		}
		
	}while(n != 5);
	
	}}