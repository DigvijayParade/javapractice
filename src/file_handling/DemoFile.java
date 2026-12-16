package file_handling;

import java.io.File;
import java.io.IOException;

public class DemoFile {

	public static void main(String[] args) {
		
		File f1 = new File("D:\\data.txt");
		
		try {
			f1.createNewFile();
			System.out.println("File Created");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
}
