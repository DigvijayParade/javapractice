package file_handling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


s
public class Danger {

	public static void main(String[] args) {
		
		File f1 = new File("D://some.txt");
		try {
			System.out.println(f1.createNewFile());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Enter text : ");
		try {
			FileWriter fr = new FileWriter(f1);
			Scanner sc = new Scanner(System.in);
			fr.write(sc.nextLine());
			fr.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			FileReader fr = new FileReader(f1);
			int ch ;
			
				while((ch = fr.read()) != -1) {
					
					System.out.print((char) ch);
				}
				fr.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
	}
}
