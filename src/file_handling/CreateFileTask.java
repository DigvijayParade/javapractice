package file_handling;

import java.io.File;
import java.io.IOException;

public class CreateFileTask {

	public static void main(String[] args) {
		
		File f1 = new File("D://DD.txt");
		try {
			System.out.println(f1.createNewFile());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println(f1.exists());
		System.out.println(f1.getAbsolutePath());
	}
}
