package file_handling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		File f1 = new File("D://database.txt");
		
		System.out.println("Creating the 1st File");
		try {
			System.out.println(f1.createNewFile());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Write in the databse.txt : ");
		try {
			FileWriter fw = new FileWriter(f1);
			
			fw.write(sc.nextLine());
			fw.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		File f2 = new File("D://This.txt");
		System.out.println("Creating 2nd File");
		try {
			System.out.println(f2.createNewFile());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Write in the This.txt file : ");
		try {
			FileWriter fw2 = new FileWriter(f2);
			
			fw2.write(sc.nextLine());
			fw2.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		sc.close();
		
		
	}
}
