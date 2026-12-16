package file_handling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Data {

	public static void main(String[] args) {
		
		
			Scanner sc = new Scanner(System.in);
					
			System.out.println("Enter data: ");

			String str = sc.nextLine();

			FileWriter w = null;
			try {
				w = new FileWriter("C:\\CyberSuccess\\info.txt");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			try {
				w.write(str);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			try {
				w.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			System.out.println("File written...");
					
			

			File f = new File("C:\\CyberSuccess\\Java\\data.txt");

			FileReader r = null;
			try {
				r = new FileReader(f);
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			int ch = 0;
			try {
				ch = r.read();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			while(ch != -1) {
				
				System.out.print((char)ch);
				try {
					ch = r.read();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
	}
}

