package file_handling;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class DemoFile {
    public static void main(String[] args) {
        File f1 = new File("D:\\data\\fileHandling");
        File f = new File(f1, "notes.txt");

        try (FileReader read = new FileReader(f)) {
            int ch;
            while ((ch = read.read()) != -1) {
                System.out.print((char) ch); // Cast int back to char
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}