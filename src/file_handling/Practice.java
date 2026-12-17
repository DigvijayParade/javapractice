package file_handling;

import java.io.File;
import java.io.FileWriter;

public class Practice {

	public static void main(String[] args) {
		
		File f = new File("D://Cyber//some");
		
		System.out.println(f.mkdirs());
		
	}
}
