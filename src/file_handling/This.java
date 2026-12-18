package file_handling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class This {

	public static void main(String[] args) {
		
		File f1 = new File("D://Jamana");
		System.out.println(f1.mkdir());
		
		File f2 = new File(f1,"Some.txt");
		try {
			System.out.println(f2.createNewFile());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			FileWriter fr = new FileWriter(f2);
			fr.write("Hello");
			fr.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			FileReader fr = new FileReader(f2);
			int ch ;
			try {
				while((ch = fr.read()) != -1 ) {
					
					System.out.print((char)ch);
				}
				fr.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}

